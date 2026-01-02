package com.workforce.scheduling.demo.service;

import com.workforce.scheduling.demo.dto.SchedulingResult;
import com.workforce.scheduling.demo.dto.ShiftResponse;
import com.workforce.scheduling.demo.entity.Availability;
import com.workforce.scheduling.demo.entity.Employee;
import com.workforce.scheduling.demo.entity.Shift;
import com.workforce.scheduling.demo.repository.AvailabilityRepository;
import com.workforce.scheduling.demo.repository.EmployeeRepository;
import com.workforce.scheduling.demo.repository.ShiftRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class SchedulingService {

    private final ShiftRepository shiftRepository;
    private final EmployeeRepository employeeRepository;
    private final AvailabilityRepository availabilityRepository;

    public SchedulingService(ShiftRepository shiftRepository,
                             EmployeeRepository employeeRepository,
                             AvailabilityRepository availabilityRepository) {
        this.shiftRepository = shiftRepository;
        this.employeeRepository = employeeRepository;
        this.availabilityRepository = availabilityRepository;
    }

    public SchedulingResult assignShifts() {
        List<Shift> unassignedShifts = shiftRepository.findByAssignedEmployeeIsNull();
        List<Employee> employees = employeeRepository.findAll();

        if (unassignedShifts.isEmpty()) {
            return new SchedulingResult(
                    Collections.emptyList(),
                    Collections.emptyList(),
                    "No unassigned shifts to process"
            );
        }

        if (employees.isEmpty()) {
            return new SchedulingResult(
                    Collections.emptyList(),
                    mapShiftsToResponses(unassignedShifts),
                    "No employees available for scheduling"
            );
        }

        Map<Long, Double> employeeHoursWorked = new HashMap<>();
        for (Employee emp : employees) {
            employeeHoursWorked.put(emp.getId(), calculateHoursWorkedThisWeek(emp.getId()));
        }

        List<Shift> assignedShifts = new ArrayList<>();
        List<Shift> remainingUnassigned = new ArrayList<>();

        unassignedShifts.sort(Comparator.comparing(Shift::getStartTime));

        for (Shift shift : unassignedShifts) {
            Employee bestCandidate = findBestCandidate(shift, employees, employeeHoursWorked);

            if (bestCandidate != null) {
                shift.setAssignedEmployee(bestCandidate);
                shiftRepository.save(shift);

                double shiftHours = calculateShiftDurationHours(shift);
                employeeHoursWorked.merge(bestCandidate.getId(), shiftHours, Double::sum);

                assignedShifts.add(shift);
            } else {
                remainingUnassigned.add(shift);
            }
        }

        String message = buildResultMessage(assignedShifts.size(), remainingUnassigned.size());

        return new SchedulingResult(
                mapShiftsToResponses(assignedShifts),
                mapShiftsToResponses(remainingUnassigned),
                message
        );
    }

    private Employee findBestCandidate(Shift shift, List<Employee> employees,
                                       Map<Long, Double> employeeHoursWorked) {
        double shiftHours = calculateShiftDurationHours(shift);

        List<Employee> eligibleEmployees = employees.stream()
                .filter(emp -> hasRequiredSkills(emp, shift))
                .filter(emp -> isAvailableForShift(emp, shift))
                .filter(emp -> !hasOverlappingShift(emp, shift))
                .filter(emp -> {
                    double currentHours = employeeHoursWorked.getOrDefault(emp.getId(), 0.0);
                    return (currentHours + shiftHours) <= emp.getMaxHoursPerWeek();
                })
                .collect(Collectors.toList());

        if (eligibleEmployees.isEmpty()) {
            return null;
        }

        return eligibleEmployees.stream()
                .min(Comparator.comparingDouble(emp -> employeeHoursWorked.getOrDefault(emp.getId(), 0.0)))
                .orElse(null);
    }

    private boolean hasRequiredSkills(Employee employee, Shift shift) {
        if (shift.getRequiredSkills() == null || shift.getRequiredSkills().isEmpty()) {
            return true;
        }
        if (employee.getSkills() == null || employee.getSkills().isEmpty()) {
            return false;
        }
        return employee.getSkills().containsAll(shift.getRequiredSkills());
    }

    private boolean isAvailableForShift(Employee employee, Shift shift) {
        DayOfWeek shiftDay = shift.getStartTime().getDayOfWeek();
        LocalTime shiftStart = shift.getStartTime().toLocalTime();
        LocalTime shiftEnd = shift.getEndTime().toLocalTime();

        List<Availability> availabilities = availabilityRepository
                .findByEmployeeIdAndDayOfWeek(employee.getId(), shiftDay);

        if (availabilities.isEmpty()) {
            return false;
        }

        for (Availability availability : availabilities) {
            if (!shiftStart.isBefore(availability.getStartTime()) &&
                !shiftEnd.isAfter(availability.getEndTime())) {
                return true;
            }
        }

        return false;
    }

    private boolean hasOverlappingShift(Employee employee, Shift shift) {
        List<Shift> overlapping = shiftRepository.findOverlappingShifts(
                employee.getId(),
                shift.getStartTime(),
                shift.getEndTime()
        );
        return !overlapping.isEmpty();
    }

    private double calculateHoursWorkedThisWeek(Long employeeId) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime weekStart = now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                .withHour(0).withMinute(0).withSecond(0);
        LocalDateTime weekEnd = weekStart.plusDays(7);

        List<Shift> weeklyShifts = shiftRepository.findEmployeeShiftsInWeek(
                employeeId, weekStart, weekEnd);

        return weeklyShifts.stream()
                .mapToDouble(this::calculateShiftDurationHours)
                .sum();
    }

    private double calculateShiftDurationHours(Shift shift) {
        return Duration.between(shift.getStartTime(), shift.getEndTime()).toMinutes() / 60.0;
    }

    private String buildResultMessage(int assigned, int unassigned) {
        if (unassigned == 0) {
            return String.format("Successfully assigned all %d shifts", assigned);
        } else if (assigned == 0) {
            return String.format("Could not assign any shifts. %d shifts remain unassigned", unassigned);
        } else {
            return String.format("Assigned %d shifts. %d shifts could not be assigned due to constraints",
                    assigned, unassigned);
        }
    }

    private List<ShiftResponse> mapShiftsToResponses(List<Shift> shifts) {
        return shifts.stream()
                .map(shift -> new ShiftResponse(
                        shift.getId(),
                        shift.getStartTime(),
                        shift.getEndTime(),
                        shift.getRequiredSkills(),
                        shift.getAssignedEmployee() != null ? shift.getAssignedEmployee().getId() : null,
                        shift.getAssignedEmployee() != null ? shift.getAssignedEmployee().getName() : null
                ))
                .collect(Collectors.toList());
    }
}


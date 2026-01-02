package com.workforce.scheduling.demo.service;

import com.workforce.scheduling.demo.dto.AvailabilityRequest;
import com.workforce.scheduling.demo.dto.AvailabilityResponse;
import com.workforce.scheduling.demo.entity.Availability;
import com.workforce.scheduling.demo.entity.Employee;
import com.workforce.scheduling.demo.exception.ResourceNotFoundException;
import com.workforce.scheduling.demo.exception.ValidationException;
import com.workforce.scheduling.demo.repository.AvailabilityRepository;
import com.workforce.scheduling.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AvailabilityService {

    private final AvailabilityRepository availabilityRepository;
    private final EmployeeRepository employeeRepository;

    public AvailabilityService(AvailabilityRepository availabilityRepository,
                               EmployeeRepository employeeRepository) {
        this.availabilityRepository = availabilityRepository;
        this.employeeRepository = employeeRepository;
    }

    public AvailabilityResponse createAvailability(AvailabilityRequest request) {
        validateAvailabilityRequest(request);

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + request.getEmployeeId()));

        Availability availability = new Availability();
        availability.setEmployee(employee);
        availability.setDayOfWeek(request.getDayOfWeek());
        availability.setStartTime(request.getStartTime());
        availability.setEndTime(request.getEndTime());

        Availability saved = availabilityRepository.save(availability);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<AvailabilityResponse> getAllAvailabilities() {
        return availabilityRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AvailabilityResponse getAvailabilityById(Long id) {
        Availability availability = availabilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Availability not found with id: " + id));
        return mapToResponse(availability);
    }

    @Transactional(readOnly = true)
    public List<AvailabilityResponse> getAvailabilitiesByEmployeeId(Long employeeId) {
        if (!employeeRepository.existsById(employeeId)) {
            throw new ResourceNotFoundException("Employee not found with id: " + employeeId);
        }
        return availabilityRepository.findByEmployeeId(employeeId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public AvailabilityResponse updateAvailability(Long id, AvailabilityRequest request) {
        validateAvailabilityRequest(request);

        Availability availability = availabilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Availability not found with id: " + id));

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + request.getEmployeeId()));

        availability.setEmployee(employee);
        availability.setDayOfWeek(request.getDayOfWeek());
        availability.setStartTime(request.getStartTime());
        availability.setEndTime(request.getEndTime());

        Availability updated = availabilityRepository.save(availability);
        return mapToResponse(updated);
    }

    public void deleteAvailability(Long id) {
        if (!availabilityRepository.existsById(id)) {
            throw new ResourceNotFoundException("Availability not found with id: " + id);
        }
        availabilityRepository.deleteById(id);
    }

    private void validateAvailabilityRequest(AvailabilityRequest request) {
        if (request.getEmployeeId() == null) {
            throw new ValidationException("Employee ID is required");
        }
        if (request.getDayOfWeek() == null) {
            throw new ValidationException("Day of week is required");
        }
        if (request.getStartTime() == null) {
            throw new ValidationException("Start time is required");
        }
        if (request.getEndTime() == null) {
            throw new ValidationException("End time is required");
        }
        if (request.getEndTime().isBefore(request.getStartTime()) ||
            request.getEndTime().equals(request.getStartTime())) {
            throw new ValidationException("End time must be after start time");
        }
    }

    private AvailabilityResponse mapToResponse(Availability availability) {
        return new AvailabilityResponse(
                availability.getId(),
                availability.getEmployee().getId(),
                availability.getEmployee().getName(),
                availability.getDayOfWeek(),
                availability.getStartTime(),
                availability.getEndTime()
        );
    }
}




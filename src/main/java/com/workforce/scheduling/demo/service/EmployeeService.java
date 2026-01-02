package com.workforce.scheduling.demo.service;

import com.workforce.scheduling.demo.dto.EmployeeRequest;
import com.workforce.scheduling.demo.dto.EmployeeResponse;
import com.workforce.scheduling.demo.entity.Employee;
import com.workforce.scheduling.demo.exception.ResourceNotFoundException;
import com.workforce.scheduling.demo.exception.ValidationException;
import com.workforce.scheduling.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeResponse createEmployee(EmployeeRequest request) {
        validateEmployeeRequest(request);

        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setSkills(request.getSkills());
        employee.setMaxHoursPerWeek(request.getMaxHoursPerWeek());

        Employee saved = employeeRepository.save(employee);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
        return mapToResponse(employee);
    }

    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
        validateEmployeeRequest(request);

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        employee.setName(request.getName());
        employee.setSkills(request.getSkills());
        employee.setMaxHoursPerWeek(request.getMaxHoursPerWeek());

        Employee updated = employeeRepository.save(employee);
        return mapToResponse(updated);
    }

    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }

    private void validateEmployeeRequest(EmployeeRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new ValidationException("Employee name is required");
        }
        if (request.getMaxHoursPerWeek() == null || request.getMaxHoursPerWeek() <= 0) {
            throw new ValidationException("Maximum hours per week must be greater than 0");
        }
        if (request.getMaxHoursPerWeek() > 168) {
            throw new ValidationException("Maximum hours per week cannot exceed 168");
        }
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getSkills(),
                employee.getMaxHoursPerWeek()
        );
    }
}



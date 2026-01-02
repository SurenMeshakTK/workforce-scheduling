package com.workforce.scheduling.demo.service;

import com.workforce.scheduling.demo.dto.ShiftRequest;
import com.workforce.scheduling.demo.dto.ShiftResponse;
import com.workforce.scheduling.demo.entity.Shift;
import com.workforce.scheduling.demo.exception.ResourceNotFoundException;
import com.workforce.scheduling.demo.exception.ValidationException;
import com.workforce.scheduling.demo.repository.ShiftRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ShiftService {

    private final ShiftRepository shiftRepository;

    public ShiftService(ShiftRepository shiftRepository) {
        this.shiftRepository = shiftRepository;
    }

    public ShiftResponse createShift(ShiftRequest request) {
        validateShiftRequest(request);

        Shift shift = new Shift();
        shift.setStartTime(request.getStartTime());
        shift.setEndTime(request.getEndTime());
        shift.setRequiredSkills(request.getRequiredSkills());

        Shift saved = shiftRepository.save(shift);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ShiftResponse> getAllShifts() {
        return shiftRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ShiftResponse getShiftById(Long id) {
        Shift shift = shiftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shift not found with id: " + id));
        return mapToResponse(shift);
    }

    public ShiftResponse updateShift(Long id, ShiftRequest request) {
        validateShiftRequest(request);

        Shift shift = shiftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shift not found with id: " + id));

        shift.setStartTime(request.getStartTime());
        shift.setEndTime(request.getEndTime());
        shift.setRequiredSkills(request.getRequiredSkills());

        Shift updated = shiftRepository.save(shift);
        return mapToResponse(updated);
    }

    public void deleteShift(Long id) {
        if (!shiftRepository.existsById(id)) {
            throw new ResourceNotFoundException("Shift not found with id: " + id);
        }
        shiftRepository.deleteById(id);
    }

    private void validateShiftRequest(ShiftRequest request) {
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

    private ShiftResponse mapToResponse(Shift shift) {
        return new ShiftResponse(
                shift.getId(),
                shift.getStartTime(),
                shift.getEndTime(),
                shift.getRequiredSkills(),
                shift.getAssignedEmployee() != null ? shift.getAssignedEmployee().getId() : null,
                shift.getAssignedEmployee() != null ? shift.getAssignedEmployee().getName() : null
        );
    }
}


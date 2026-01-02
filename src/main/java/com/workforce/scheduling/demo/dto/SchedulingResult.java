package com.workforce.scheduling.demo.dto;

import java.util.ArrayList;
import java.util.List;

public class SchedulingResult {

    private List<ShiftResponse> assignedShifts = new ArrayList<>();
    private List<ShiftResponse> unassignedShifts = new ArrayList<>();
    private String message;

    public SchedulingResult() {
    }

    public SchedulingResult(List<ShiftResponse> assignedShifts, List<ShiftResponse> unassignedShifts, String message) {
        this.assignedShifts = assignedShifts;
        this.unassignedShifts = unassignedShifts;
        this.message = message;
    }

    public List<ShiftResponse> getAssignedShifts() {
        return assignedShifts;
    }

    public void setAssignedShifts(List<ShiftResponse> assignedShifts) {
        this.assignedShifts = assignedShifts;
    }

    public List<ShiftResponse> getUnassignedShifts() {
        return unassignedShifts;
    }

    public void setUnassignedShifts(List<ShiftResponse> unassignedShifts) {
        this.unassignedShifts = unassignedShifts;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}


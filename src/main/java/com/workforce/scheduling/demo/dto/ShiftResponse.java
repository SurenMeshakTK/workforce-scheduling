package com.workforce.scheduling.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ShiftResponse {

    private Long id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private List<String> requiredSkills;
    private Long assignedEmployeeId;
    private String assignedEmployeeName;

    public ShiftResponse() {
    }

    public ShiftResponse(Long id, LocalDateTime startTime, LocalDateTime endTime,
                         List<String> requiredSkills, Long assignedEmployeeId, String assignedEmployeeName) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.requiredSkills = requiredSkills;
        this.assignedEmployeeId = assignedEmployeeId;
        this.assignedEmployeeName = assignedEmployeeName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public List<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(List<String> requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public Long getAssignedEmployeeId() {
        return assignedEmployeeId;
    }

    public void setAssignedEmployeeId(Long assignedEmployeeId) {
        this.assignedEmployeeId = assignedEmployeeId;
    }

    public String getAssignedEmployeeName() {
        return assignedEmployeeName;
    }

    public void setAssignedEmployeeName(String assignedEmployeeName) {
        this.assignedEmployeeName = assignedEmployeeName;
    }
}


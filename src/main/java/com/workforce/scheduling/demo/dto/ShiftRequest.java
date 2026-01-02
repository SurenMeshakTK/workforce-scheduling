package com.workforce.scheduling.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ShiftRequest {

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private List<String> requiredSkills;

    public ShiftRequest() {
    }

    public ShiftRequest(LocalDateTime startTime, LocalDateTime endTime, List<String> requiredSkills) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.requiredSkills = requiredSkills;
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
}


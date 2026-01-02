package com.workforce.scheduling.demo.dto;

import java.util.List;

public class EmployeeRequest {

    private String name;
    private List<String> skills;
    private Integer maxHoursPerWeek;

    public EmployeeRequest() {
    }

    public EmployeeRequest(String name, List<String> skills, Integer maxHoursPerWeek) {
        this.name = name;
        this.skills = skills;
        this.maxHoursPerWeek = maxHoursPerWeek;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public Integer getMaxHoursPerWeek() {
        return maxHoursPerWeek;
    }

    public void setMaxHoursPerWeek(Integer maxHoursPerWeek) {
        this.maxHoursPerWeek = maxHoursPerWeek;
    }
}



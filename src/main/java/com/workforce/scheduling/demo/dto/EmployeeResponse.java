package com.workforce.scheduling.demo.dto;

import java.util.List;

public class EmployeeResponse {

    private Long id;
    private String name;
    private List<String> skills;
    private Integer maxHoursPerWeek;

    public EmployeeResponse() {
    }

    public EmployeeResponse(Long id, String name, List<String> skills, Integer maxHoursPerWeek) {
        this.id = id;
        this.name = name;
        this.skills = skills;
        this.maxHoursPerWeek = maxHoursPerWeek;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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


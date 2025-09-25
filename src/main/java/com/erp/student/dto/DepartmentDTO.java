package com.erp.student.dto;

public class DepartmentDTO {
    private Long departmentId;
    private String name;
    private String hodName;

    // Getters & Setters
    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getHodName() { return hodName; }
    public void setHodName(String hodName) { this.hodName = hodName; }
}

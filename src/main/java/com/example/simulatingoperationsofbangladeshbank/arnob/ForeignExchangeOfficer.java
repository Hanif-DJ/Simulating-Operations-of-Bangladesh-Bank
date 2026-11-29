package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.lang.reflect.Constructor;
import java.time.LocalDate;

public class ForeignExchangeOfficer {

    private String userId, name, departmentId, assignedRole;

    public ForeignExchangeOfficer(String userId, String name, String departmentId, String assignedRole) {
        this.userId = userId;
        this.name = name;
        this.departmentId = departmentId;
        this.assignedRole = assignedRole;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getAssignedRole() {
        return assignedRole;
    }

    public void setAssignedRole(String assignedRole) {
        this.assignedRole = assignedRole;
    }

    @Override
    public String toString() {
        return "ForeignExchangeOfficer{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", departmentId='" + departmentId + '\'' +
                ", assignedRole='" + assignedRole + '\'' +
                '}';
    }

    //custom method//

}

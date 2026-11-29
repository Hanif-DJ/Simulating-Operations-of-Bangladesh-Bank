package com.example.simulatingoperationsofbangladeshbank.arnob;

public class PaymentSystemOfficer {
    private String userId, name, departmentId;

    public PaymentSystemOfficer(String userId, String name, String departmentId) {
        this.userId = userId;
        this.name = name;
        this.departmentId = departmentId;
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

    @Override
    public String toString() {
        return "PaymentSystemOfficer{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", departmentId='" + departmentId + '\'' +
                '}';
    }
}

package com.example.simulatingoperationsofbangladeshbank.ZahidulHaque;

import java.io.Serializable;

public class User implements Serializable {
    /* User-3: Executive Director (U3) */
    /* User-4 : BanksupervisionOfficer (U4) */

    private String userId;
    private String userPass;
    private String name;
    private String departmentId;
    private String userRole;

    public User(String userId, String userPass, String name, String departmentId, String userRole) {
        this.userId = userId;
        this.userPass = userPass;
        this.name = name;
        this.departmentId = departmentId;
        this.userRole = userRole;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserPass() {
        return userPass;
    }

    public String getName() {
        return name;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserPass(String userPass) {
        this.userPass = userPass;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", userPass='" + userPass + '\'' +
                ", name='" + name + '\'' +
                ", departmentId='" + departmentId + '\'' +
                ", userRole='" + userRole + '\'' +
                '}';
    }
}

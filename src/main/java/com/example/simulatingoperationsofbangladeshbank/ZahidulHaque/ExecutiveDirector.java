package com.example.simulatingoperationsofbangladeshbank.ZahidulHaque;


public class ExecutiveDirector extends User {

    /*ExecutiveDirector subclass inherits from User superclass*/
    public ExecutiveDirector(String userId, String userPass, String name, String departmentId, String userRole) {
        super(userId, userPass, name, departmentId, userRole);
    }

    @Override
    public String toString() {
        return "ExecutiveDirector{" +
                "userId='" + getUserId() + '\'' +
                ", name='" + getName() + '\'' +
                ", departmentId='" + getDepartmentId() + '\'' +
                '}';
    }

    /*Custom UML Method*/

    public boolean belongsToDepartment(String targetDeptId) {
        if (getDepartmentId() != null && getDepartmentId().equals(targetDeptId)) {
            return true;
        } else {
            return false;
        }
    }
}

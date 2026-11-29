package com.example.simulatingoperationsofbangladeshbank.abuhanif;

import com.example.simulatingoperationsofbangladeshbank.User;

public class DeputyGovernor extends User {
    private String assignedDivision;
    public DeputyGovernor(String userId, String name, String password, String role) {
        super(userId, name, password, role);
    }

    public String getAssignedDivision() {
        return assignedDivision;
    }

    public void setAssignedDivision(String assignedDivision) {
        this.assignedDivision = assignedDivision;
    }
    public boolean requiresGovernorEscalation(String severity) {
        return (severity.equalsIgnoreCase("High"))||severity.equalsIgnoreCase("Critical");
    }

    @Override
    public String getDashboardFxml() {
        return "DeputyGovernor.fxml";
    }
}

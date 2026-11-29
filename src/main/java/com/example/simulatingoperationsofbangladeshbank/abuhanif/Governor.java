package com.example.simulatingoperationsofbangladeshbank.abuhanif;

import com.example.simulatingoperationsofbangladeshbank.User;

public class Governor extends User {
    private String officeTerm;
    public Governor(String userId, String name, String password, String officeTerm) {
        super(userId, name, password, "Governor");
        this.officeTerm = officeTerm;
    }

    public String getOfficeTerm() {
        return officeTerm;
    }

    public void setOfficeTerm(String officeTerm) {
        this.officeTerm = officeTerm;
    }
    public boolean canFinalizeDecision(String currentStatus) {
        return !(currentStatus.equalsIgnoreCase("Approved")) &&!(currentStatus.equalsIgnoreCase("Rejected"));
    }
    @Override
    public String getDashboardFxml() {
        return "Governor.fxml";
    }
}

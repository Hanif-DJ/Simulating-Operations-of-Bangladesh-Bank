package com.example.simulatingoperationsofbangladeshbank.ZahidulHaque;

public class BankSupervisionOfficer extends User {
    private String assignBankId;

    /*BanksupervisionOfficer subclass inherits from User superclass*/
    public BankSupervisionOfficer(String userId, String userPass, String name, String departmentId, String userRole, String assignBankId) {
        super(userId, userPass, name, departmentId, userRole);
        this.assignBankId = assignBankId;
    }

    public String getAssignBankId() {
        return assignBankId;
    }

    public void setAssignBankId(String assignBankId) {
        this.assignBankId = assignBankId;
    }

    @Override
    public String toString() {
        return "BankSupervisionOfficer{" +
                "userId='" + getUserId() + '\'' +
                ", name='" + getName() + '\'' +
                ", departmentId='" + getDepartmentId() + '\'' +
                ", assignBankId='" + assignBankId + '\'' +
                '}';
    }

    /*Custom UML Method*/

    public boolean isAssignedToBank(String targetBankId) {
        if (this.assignBankId != null && this.assignBankId.equals(targetBankId)) {
            return true;
        } else {
            return false;
        }
    }
}

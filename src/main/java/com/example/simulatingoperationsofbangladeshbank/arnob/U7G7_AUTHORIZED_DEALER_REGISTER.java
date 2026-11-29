package com.example.simulatingoperationsofbangladeshbank.arnob;

public class U7G7_AUTHORIZED_DEALER_REGISTER {

    private String dealerCode, dealerName, dealerStatus;

    public U7G7_AUTHORIZED_DEALER_REGISTER(String dealerCode, String dealerName, String dealerStatus) {
        this.dealerCode = dealerCode;
        this.dealerName = dealerName;
        this.dealerStatus = dealerStatus;
    }

    public String getDealerCode() {
        return dealerCode;
    }

    public void setDealerCode(String dealerCode) {
        this.dealerCode = dealerCode;
    }

    public String getDealerName() {
        return dealerName;
    }

    public void setDealerName(String dealerName) {
        this.dealerName = dealerName;
    }

    public String getDealerStatus() {
        return dealerStatus;
    }

    public void setDealerStatus(String dealerStatus) {
        this.dealerStatus = dealerStatus;
    }

    @Override
    public String toString() {
        return "U7G7_AUTHORIZED_DEALER_REGISTER{" +
                "dealerCode='" + dealerCode + '\'' +
                ", dealerName='" + dealerName + '\'' +
                ", dealerStatus='" + dealerStatus + '\'' +
                '}';
    }
}

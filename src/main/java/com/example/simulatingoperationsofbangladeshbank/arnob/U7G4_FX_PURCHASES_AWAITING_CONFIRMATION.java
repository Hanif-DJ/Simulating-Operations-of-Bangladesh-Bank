package com.example.simulatingoperationsofbangladeshbank.arnob;

public class U7G4_FX_PURCHASES_AWAITING_CONFIRMATION {
    private String purchaseID, purchaseCurrencyCode, purchaseStatus;
    private float amount;

    public U7G4_FX_PURCHASES_AWAITING_CONFIRMATION(String purchaseID, String purchaseCurrencyCode, String purchaseStatus, float amount) {
        this.purchaseID = purchaseID;
        this.purchaseCurrencyCode = purchaseCurrencyCode;
        this.purchaseStatus = purchaseStatus;
        this.amount = amount;
    }

    public String getPurchaseID() {
        return purchaseID;
    }

    public void setPurchaseID(String purchaseID) {
        this.purchaseID = purchaseID;
    }

    public String getPurchaseCurrencyCode() {
        return purchaseCurrencyCode;
    }

    public void setPurchaseCurrencyCode(String purchaseCurrencyCode) {
        this.purchaseCurrencyCode = purchaseCurrencyCode;
    }

    public String getPurchaseStatus() {
        return purchaseStatus;
    }

    public void setPurchaseStatus(String purchaseStatus) {
        this.purchaseStatus = purchaseStatus;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "U7G4_FX_PURCHASES_AWAITING_CONFIRMATION{" +
                "purchaseID='" + purchaseID + '\'' +
                ", purchaseCurrencyCode='" + purchaseCurrencyCode + '\'' +
                ", purchaseStatus='" + purchaseStatus + '\'' +
                ", amount=" + amount +
                '}';
    }
}

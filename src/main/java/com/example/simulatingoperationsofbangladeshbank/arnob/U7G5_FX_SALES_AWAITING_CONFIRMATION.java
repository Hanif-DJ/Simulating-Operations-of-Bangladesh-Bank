package com.example.simulatingoperationsofbangladeshbank.arnob;

public class U7G5_FX_SALES_AWAITING_CONFIRMATION {
    private String saleID, salesCurrencyCode, saleStatus;
    private float amount, sellRate;

    public U7G5_FX_SALES_AWAITING_CONFIRMATION(String saleID, String salesCurrencyCode, String saleStatus, float amount, float sellRate) {
        this.saleID = saleID;
        this.salesCurrencyCode = salesCurrencyCode;
        this.saleStatus = saleStatus;
        this.amount = amount;
        this.sellRate = sellRate;
    }

    @Override
    public String toString() {
        return "U7G5_FX_SALES_AWAITING_CONFIRMATION{" +
                "saleID='" + saleID + '\'' +
                ", salesCurrencyCode='" + salesCurrencyCode + '\'' +
                ", saleStatus='" + saleStatus + '\'' +
                ", amount=" + amount +
                ", sellRate=" + sellRate +
                '}';
    }

    public String getSaleID() {
        return saleID;
    }

    public void setSaleID(String saleID) {
        this.saleID = saleID;
    }

    public String getSalesCurrencyCode() {
        return salesCurrencyCode;
    }

    public void setSalesCurrencyCode(String salesCurrencyCode) {
        this.salesCurrencyCode = salesCurrencyCode;
    }

    public String getSaleStatus() {
        return saleStatus;
    }

    public void setSaleStatus(String saleStatus) {
        this.saleStatus = saleStatus;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public float getSellRate() {
        return sellRate;
    }

    public void setSellRate(float sellRate) {
        this.sellRate = sellRate;
    }
}

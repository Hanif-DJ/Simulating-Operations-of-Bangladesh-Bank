package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.time.LocalDate;

public class U7G1_Daily_FX_Rate_Register {

    private String currencyCode;
    private float buyRate, sellRate;
    private LocalDate effectiveDate;

    public U7G1_Daily_FX_Rate_Register(String currencyCode, float buyRate, float sellRate, LocalDate effectiveDate) {
        this.currencyCode = currencyCode;
        this.buyRate = buyRate;
        this.sellRate = sellRate;
        this.effectiveDate = effectiveDate;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public float getBuyRate() {
        return buyRate;
    }

    public void setBuyRate(float buyRate) {
        this.buyRate = buyRate;
    }

    public float getSellRate() {
        return sellRate;
    }

    public void setSellRate(float sellRate) {
        this.sellRate = sellRate;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    @Override
    public String toString() {
        return "U7G1_Daily_FX_Rate_Register{" +
                "currencyCode='" + currencyCode + '\'' +
                ", buyRate=" + buyRate +
                ", sellRate=" + sellRate +
                ", effectiveDate=" + effectiveDate +
                '}';
    }
}

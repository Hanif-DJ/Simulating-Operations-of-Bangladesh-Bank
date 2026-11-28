package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.lang.reflect.Constructor;
import java.time.LocalDate;

public class ForeignExchangeOfficer {

    // All String Fields
    private String transactionType, purchaseID, dealerCode, dealerName,
            purchaseCurrencyCode, sellscurrencyCode, monitorCurrencyCode,
            reserveCurrencyCode, reportType;

    // All float Fields
    private float buyRate, sellRate, amount, amount2, amount3,
            reserveBalance;

    // All LocalDate Fields
    private LocalDate fromDate, toDate, instructionDate,
            effectiveDate, asOfDate;

//    Constructor
    public ForeignExchangeOfficer(String transactionType, String purchaseID, String dealerCode, String dealerName, String purchaseCurrencyCode, String sellscurrencyCode, String monitorCurrencyCode, String reserveCurrencyCode, String reportType, float buyRate, float sellRate, float amount, float amount2, float amount3, float reserveBalance, LocalDate fromDate, LocalDate toDate, LocalDate instructionDate, LocalDate effectiveDate, LocalDate asOfDate) {
        this.transactionType = transactionType;
        this.purchaseID = purchaseID;
        this.dealerCode = dealerCode;
        this.dealerName = dealerName;
        this.purchaseCurrencyCode = purchaseCurrencyCode;
        this.sellscurrencyCode = sellscurrencyCode;
        this.monitorCurrencyCode = monitorCurrencyCode;
        this.reserveCurrencyCode = reserveCurrencyCode;
        this.reportType = reportType;
        this.buyRate = buyRate;
        this.sellRate = sellRate;
        this.amount = amount;
        this.amount2 = amount2;
        this.amount3 = amount3;
        this.reserveBalance = reserveBalance;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.instructionDate = instructionDate;
        this.effectiveDate = effectiveDate;
        this.asOfDate = asOfDate;
    }

//    getter & setter
    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getPurchaseID() {
        return purchaseID;
    }

    public void setPurchaseID(String purchaseID) {
        this.purchaseID = purchaseID;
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

    public String getPurchaseCurrencyCode() {
        return purchaseCurrencyCode;
    }

    public void setPurchaseCurrencyCode(String purchaseCurrencyCode) {
        this.purchaseCurrencyCode = purchaseCurrencyCode;
    }

    public String getSellscurrencyCode() {
        return sellscurrencyCode;
    }

    public void setSellscurrencyCode(String sellscurrencyCode) {
        this.sellscurrencyCode = sellscurrencyCode;
    }

    public String getMonitorCurrencyCode() {
        return monitorCurrencyCode;
    }

    public void setMonitorCurrencyCode(String monitorCurrencyCode) {
        this.monitorCurrencyCode = monitorCurrencyCode;
    }

    public String getReserveCurrencyCode() {
        return reserveCurrencyCode;
    }

    public void setReserveCurrencyCode(String reserveCurrencyCode) {
        this.reserveCurrencyCode = reserveCurrencyCode;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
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

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public float getAmount2() {
        return amount2;
    }

    public void setAmount2(float amount2) {
        this.amount2 = amount2;
    }

    public float getAmount3() {
        return amount3;
    }

    public void setAmount3(float amount3) {
        this.amount3 = amount3;
    }

    public float getReserveBalance() {
        return reserveBalance;
    }

    public void setReserveBalance(float reserveBalance) {
        this.reserveBalance = reserveBalance;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    public LocalDate getInstructionDate() {
        return instructionDate;
    }

    public void setInstructionDate(LocalDate instructionDate) {
        this.instructionDate = instructionDate;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public LocalDate getAsOfDate() {
        return asOfDate;
    }

    public void setAsOfDate(LocalDate asOfDate) {
        this.asOfDate = asOfDate;
    }


//    toString
    @Override
    public String toString() {
        return "ForeignExchangeOfficer{" +
                "transactionType='" + transactionType + '\'' +
                ", purchaseID='" + purchaseID + '\'' +
                ", dealerCode='" + dealerCode + '\'' +
                ", dealerName='" + dealerName + '\'' +
                ", purchaseCurrencyCode='" + purchaseCurrencyCode + '\'' +
                ", sellscurrencyCode='" + sellscurrencyCode + '\'' +
                ", monitorCurrencyCode='" + monitorCurrencyCode + '\'' +
                ", reserveCurrencyCode='" + reserveCurrencyCode + '\'' +
                ", reportType='" + reportType + '\'' +
                ", buyRate=" + buyRate +
                ", sellRate=" + sellRate +
                ", amount=" + amount +
                ", amount2=" + amount2 +
                ", amount3=" + amount3 +
                ", reserveBalance=" + reserveBalance +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                ", instructionDate=" + instructionDate +
                ", effectiveDate=" + effectiveDate +
                ", asOfDate=" + asOfDate +
                '}';
    }

//    Custom mathod
}

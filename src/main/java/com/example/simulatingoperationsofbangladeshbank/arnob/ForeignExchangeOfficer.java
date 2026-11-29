package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.lang.reflect.Constructor;
import java.time.LocalDate;

public class ForeignExchangeOfficer {

    private String transactionType, currencyCode, reserveCurrencyCode,
            purchaseCurrencyCode, salesCurrencyCode, purchaseStatus,
            saleStatus, monitorCurrencyCode, movementType,
            dealerName, dealerStatus, reportType, transactionID,
            instructionID, purchaseID, saleID, dealerCode;

    private float buyRate, sellRate, amount, amount2, amount3,
            reserveBalance, movementAmount, balance;

    private LocalDate effectiveDate, instructionDate, asOfDate,
            fromDate, toDate, monitorToDate, reportToDate, generatedOn;

    public ForeignExchangeOfficer(String transactionType, String currencyCode, String reserveCurrencyCode, String purchaseCurrencyCode, String salesCurrencyCode, String purchaseStatus, String saleStatus, String monitorCurrencyCode, String movementType, String dealerName, String dealerStatus, String reportType, String transactionID, String instructionID, String purchaseID, String saleID, String dealerCode, float buyRate, float sellRate, float amount, float amount2, float amount3, float reserveBalance, float movementAmount, float balance, LocalDate effectiveDate, LocalDate instructionDate, LocalDate asOfDate, LocalDate fromDate, LocalDate toDate, LocalDate monitorToDate, LocalDate reportToDate, LocalDate generatedOn) {
        this.transactionType = transactionType;
        this.currencyCode = currencyCode;
        this.reserveCurrencyCode = reserveCurrencyCode;
        this.purchaseCurrencyCode = purchaseCurrencyCode;
        this.salesCurrencyCode = salesCurrencyCode;
        this.purchaseStatus = purchaseStatus;
        this.saleStatus = saleStatus;
        this.monitorCurrencyCode = monitorCurrencyCode;
        this.movementType = movementType;
        this.dealerName = dealerName;
        this.dealerStatus = dealerStatus;
        this.reportType = reportType;
        this.transactionID = transactionID;
        this.instructionID = instructionID;
        this.purchaseID = purchaseID;
        this.saleID = saleID;
        this.dealerCode = dealerCode;
        this.buyRate = buyRate;
        this.sellRate = sellRate;
        this.amount = amount;
        this.amount2 = amount2;
        this.amount3 = amount3;
        this.reserveBalance = reserveBalance;
        this.movementAmount = movementAmount;
        this.balance = balance;
        this.effectiveDate = effectiveDate;
        this.instructionDate = instructionDate;
        this.asOfDate = asOfDate;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.monitorToDate = monitorToDate;
        this.reportToDate = reportToDate;
        this.generatedOn = generatedOn;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getReserveCurrencyCode() {
        return reserveCurrencyCode;
    }

    public void setReserveCurrencyCode(String reserveCurrencyCode) {
        this.reserveCurrencyCode = reserveCurrencyCode;
    }

    public String getPurchaseCurrencyCode() {
        return purchaseCurrencyCode;
    }

    public void setPurchaseCurrencyCode(String purchaseCurrencyCode) {
        this.purchaseCurrencyCode = purchaseCurrencyCode;
    }

    public String getSalesCurrencyCode() {
        return salesCurrencyCode;
    }

    public void setSalesCurrencyCode(String salesCurrencyCode) {
        this.salesCurrencyCode = salesCurrencyCode;
    }

    public String getPurchaseStatus() {
        return purchaseStatus;
    }

    public void setPurchaseStatus(String purchaseStatus) {
        this.purchaseStatus = purchaseStatus;
    }

    public String getSaleStatus() {
        return saleStatus;
    }

    public void setSaleStatus(String saleStatus) {
        this.saleStatus = saleStatus;
    }

    public String getMonitorCurrencyCode() {
        return monitorCurrencyCode;
    }

    public void setMonitorCurrencyCode(String monitorCurrencyCode) {
        this.monitorCurrencyCode = monitorCurrencyCode;
    }

    public String getMovementType() {
        return movementType;
    }

    public void setMovementType(String movementType) {
        this.movementType = movementType;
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

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void setTransactionID(String transactionID) {
        this.transactionID = transactionID;
    }

    public String getInstructionID() {
        return instructionID;
    }

    public void setInstructionID(String instructionID) {
        this.instructionID = instructionID;
    }

    public String getPurchaseID() {
        return purchaseID;
    }

    public void setPurchaseID(String purchaseID) {
        this.purchaseID = purchaseID;
    }

    public String getSaleID() {
        return saleID;
    }

    public void setSaleID(String saleID) {
        this.saleID = saleID;
    }

    public String getDealerCode() {
        return dealerCode;
    }

    public void setDealerCode(String dealerCode) {
        this.dealerCode = dealerCode;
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

    public float getMovementAmount() {
        return movementAmount;
    }

    public void setMovementAmount(float movementAmount) {
        this.movementAmount = movementAmount;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public LocalDate getInstructionDate() {
        return instructionDate;
    }

    public void setInstructionDate(LocalDate instructionDate) {
        this.instructionDate = instructionDate;
    }

    public LocalDate getAsOfDate() {
        return asOfDate;
    }

    public void setAsOfDate(LocalDate asOfDate) {
        this.asOfDate = asOfDate;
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

    public LocalDate getMonitorToDate() {
        return monitorToDate;
    }

    public void setMonitorToDate(LocalDate monitorToDate) {
        this.monitorToDate = monitorToDate;
    }

    public LocalDate getReportToDate() {
        return reportToDate;
    }

    public void setReportToDate(LocalDate reportToDate) {
        this.reportToDate = reportToDate;
    }

    public LocalDate getGeneratedOn() {
        return generatedOn;
    }

    public void setGeneratedOn(LocalDate generatedOn) {
        this.generatedOn = generatedOn;
    }

    @Override
    public String toString() {
        return "ForeignExchangeOfficer{" +
                "transactionType='" + transactionType + '\'' +
                ", currencyCode='" + currencyCode + '\'' +
                ", reserveCurrencyCode='" + reserveCurrencyCode + '\'' +
                ", purchaseCurrencyCode='" + purchaseCurrencyCode + '\'' +
                ", salesCurrencyCode='" + salesCurrencyCode + '\'' +
                ", purchaseStatus='" + purchaseStatus + '\'' +
                ", saleStatus='" + saleStatus + '\'' +
                ", monitorCurrencyCode='" + monitorCurrencyCode + '\'' +
                ", movementType='" + movementType + '\'' +
                ", dealerName='" + dealerName + '\'' +
                ", dealerStatus='" + dealerStatus + '\'' +
                ", reportType='" + reportType + '\'' +
                ", transactionID='" + transactionID + '\'' +
                ", instructionID='" + instructionID + '\'' +
                ", purchaseID='" + purchaseID + '\'' +
                ", saleID='" + saleID + '\'' +
                ", dealerCode='" + dealerCode + '\'' +
                ", buyRate=" + buyRate +
                ", sellRate=" + sellRate +
                ", amount=" + amount +
                ", amount2=" + amount2 +
                ", amount3=" + amount3 +
                ", reserveBalance=" + reserveBalance +
                ", movementAmount=" + movementAmount +
                ", balance=" + balance +
                ", effectiveDate=" + effectiveDate +
                ", instructionDate=" + instructionDate +
                ", asOfDate=" + asOfDate +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                ", monitorToDate=" + monitorToDate +
                ", reportToDate=" + reportToDate +
                ", generatedOn=" + generatedOn +
                '}';
    }
    /*Custom UML Method*/

    public boolean isDealerActive() {
        if (this.dealerStatus != null && this.dealerStatus.equals("Active")) {
            return true;
        } else {
            return false;
        }
    }
}

package com.example.simulatingoperationsofbangladeshbank.arnob;

import java.time.LocalDate;

public class U8G8_PAYMENT_SYSTEM_REPORTS {

    private String reportType;
    private LocalDate fromDate, toDate;

    public U8G8_PAYMENT_SYSTEM_REPORTS(String reportType, LocalDate fromDate, LocalDate toDate) {
        this.reportType = reportType;
        this.fromDate = fromDate;
        this.toDate = toDate;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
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

    @Override
    public String toString() {
        return "U8G8_PAYMENT_SYSTEM_REPORTS{" +
                "reportType='" + reportType + '\'' +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                '}';
    }
}

package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Income Report model for tracking project financial performance
 * Students submit periodic reports on their project earnings
 */
public class IncomeReport {
    private int reportId;
    private int projectId;
    private String reportPeriod; // e.g., "January 2025", "Q1 2025"
    private BigDecimal totalRevenue;
    private BigDecimal totalExpenses;
    private BigDecimal netIncome;
    private String notes;
    private Timestamp reportDate;
    private boolean isVerified;
    private Integer verifiedBy; // Admin/Mentor user ID
    
    // Constructors
    public IncomeReport() {}
    
    public IncomeReport(int projectId, String reportPeriod, BigDecimal totalRevenue, 
                        BigDecimal totalExpenses) {
        this.projectId = projectId;
        this.reportPeriod = reportPeriod;
        this.totalRevenue = totalRevenue;
        this.totalExpenses = totalExpenses;
        this.netIncome = totalRevenue.subtract(totalExpenses);
        this.isVerified = false;
    }
    
    // Getters and Setters
    public int getReportId() {
        return reportId;
    }
    
    public void setReportId(int reportId) {
        this.reportId = reportId;
    }
    
    public int getProjectId() {
        return projectId;
    }
    
    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }
    
    public String getReportPeriod() {
        return reportPeriod;
    }
    
    public void setReportPeriod(String reportPeriod) {
        this.reportPeriod = reportPeriod;
    }
    
    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
    
    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
    
    public BigDecimal getTotalExpenses() {
        return totalExpenses;
    }
    
    public void setTotalExpenses(BigDecimal totalExpenses) {
        this.totalExpenses = totalExpenses;
    }
    
    public BigDecimal getNetIncome() {
        return netIncome;
    }
    
    public void setNetIncome(BigDecimal netIncome) {
        this.netIncome = netIncome;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public Timestamp getReportDate() {
        return reportDate;
    }
    
    public void setReportDate(Timestamp reportDate) {
        this.reportDate = reportDate;
    }
    
    public boolean isVerified() {
        return isVerified;
    }
    
    public void setVerified(boolean verified) {
        isVerified = verified;
    }
    
    public Integer getVerifiedBy() {
        return verifiedBy;
    }
    
    public void setVerifiedBy(Integer verifiedBy) {
        this.verifiedBy = verifiedBy;
    }
    
    public void calculateNetIncome() {
        if (totalRevenue != null && totalExpenses != null) {
            this.netIncome = totalRevenue.subtract(totalExpenses);
        }
    }
    
    @Override
    public String toString() {
        return "IncomeReport{" +
                "reportId=" + reportId +
                ", period='" + reportPeriod + '\'' +
                ", revenue=" + totalRevenue +
                ", expenses=" + totalExpenses +
                ", netIncome=" + netIncome +
                ", verified=" + isVerified +
                '}';
    }
}

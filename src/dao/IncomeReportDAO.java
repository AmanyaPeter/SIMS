package dao;

import model.IncomeReport;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for IncomeReport operations
 */
public class IncomeReportDAO {
    private static final Logger LOGGER = Logger.getLogger(IncomeReportDAO.class.getName());
    
    public boolean create(IncomeReport report) {
        String sql = "INSERT INTO income_reports (project_id, report_period, total_revenue, " +
                     "total_expenses, notes) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            report.calculateNetIncome(); // Calculate before saving
            
            stmt.setInt(1, report.getProjectId());
            stmt.setString(2, report.getReportPeriod());
            stmt.setBigDecimal(3, report.getTotalRevenue());
            stmt.setBigDecimal(4, report.getTotalExpenses());
            stmt.setString(5, report.getNotes());
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        report.setReportId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error creating income report", e);
        }
        return false;
    }
    
    public IncomeReport getById(int reportId) {
        String sql = "SELECT * FROM income_reports WHERE report_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, reportId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToReport(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting report by ID: " + reportId, e);
        }
        return null;
    }
    
    public List<IncomeReport> getByProjectId(int projectId) {
        List<IncomeReport> reports = new ArrayList<>();
        String sql = "SELECT * FROM income_reports WHERE project_id = ? ORDER BY report_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, projectId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    reports.add(mapResultSetToReport(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting reports by project ID: " + projectId, e);
        }
        return reports;
    }
    
    public List<IncomeReport> getAll() {
        List<IncomeReport> reports = new ArrayList<>();
        String sql = "SELECT * FROM income_reports ORDER BY report_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                reports.add(mapResultSetToReport(rs));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting all reports", e);
        }
        return reports;
    }
    
    public boolean update(IncomeReport report) {
        String sql = "UPDATE income_reports SET report_period = ?, total_revenue = ?, " +
                     "total_expenses = ?, notes = ? WHERE report_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            report.calculateNetIncome(); // Recalculate before updating
            
            stmt.setString(1, report.getReportPeriod());
            stmt.setBigDecimal(2, report.getTotalRevenue());
            stmt.setBigDecimal(3, report.getTotalExpenses());
            stmt.setString(4, report.getNotes());
            stmt.setInt(5, report.getReportId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating income report", e);
        }
        return false;
    }
    
    public boolean verifyReport(int reportId, int verifiedByUserId) {
        String sql = "UPDATE income_reports SET is_verified = TRUE, verified_by = ? WHERE report_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, verifiedByUserId);
            stmt.setInt(2, reportId);
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error verifying report", e);
        }
        return false;
    }
    
    public boolean delete(int reportId) {
        String sql = "DELETE FROM income_reports WHERE report_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, reportId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error deleting income report", e);
        }
        return false;
    }
    
    private IncomeReport mapResultSetToReport(ResultSet rs) throws SQLException {
        IncomeReport report = new IncomeReport();
        report.setReportId(rs.getInt("report_id"));
        report.setProjectId(rs.getInt("project_id"));
        report.setReportPeriod(rs.getString("report_period"));
        report.setTotalRevenue(rs.getBigDecimal("total_revenue"));
        report.setTotalExpenses(rs.getBigDecimal("total_expenses"));
        report.setNetIncome(rs.getBigDecimal("net_income"));
        report.setNotes(rs.getString("notes"));
        report.setReportDate(rs.getTimestamp("report_date"));
        report.setVerified(rs.getBoolean("is_verified"));
        int verifiedBy = rs.getInt("verified_by");
        report.setVerifiedBy(rs.wasNull() ? null : verifiedBy);
        return report;
    }
}

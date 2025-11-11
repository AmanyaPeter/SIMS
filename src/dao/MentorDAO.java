package dao;

import model.Mentor;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for Mentor operations
 */
public class MentorDAO {
    private static final Logger LOGGER = Logger.getLogger(MentorDAO.class.getName());
    
    public boolean create(Mentor mentor) {
        String sql = "INSERT INTO mentors (user_id, full_name, email, specialization, " +
                     "organization, phone_number) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, mentor.getUserId());
            stmt.setString(2, mentor.getFullName());
            stmt.setString(3, mentor.getEmail());
            stmt.setString(4, mentor.getSpecialization());
            stmt.setString(5, mentor.getOrganization());
            stmt.setString(6, mentor.getPhoneNumber());
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        mentor.setMentorId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error creating mentor", e);
        }
        return false;
    }
    
    public Mentor getById(int mentorId) {
        String sql = "SELECT * FROM mentors WHERE mentor_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, mentorId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToMentor(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting mentor by ID: " + mentorId, e);
        }
        return null;
    }
    
    public Mentor getByUserId(int userId) {
        String sql = "SELECT * FROM mentors WHERE user_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToMentor(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting mentor by user ID: " + userId, e);
        }
        return null;
    }
    
    public List<Mentor> getAll() {
        List<Mentor> mentors = new ArrayList<>();
        String sql = "SELECT * FROM mentors ORDER BY full_name";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                mentors.add(mapResultSetToMentor(rs));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting all mentors", e);
        }
        return mentors;
    }
    
    public boolean update(Mentor mentor) {
        String sql = "UPDATE mentors SET full_name = ?, email = ?, specialization = ?, " +
                     "organization = ?, phone_number = ? WHERE mentor_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, mentor.getFullName());
            stmt.setString(2, mentor.getEmail());
            stmt.setString(3, mentor.getSpecialization());
            stmt.setString(4, mentor.getOrganization());
            stmt.setString(5, mentor.getPhoneNumber());
            stmt.setInt(6, mentor.getMentorId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating mentor", e);
        }
        return false;
    }
    
    public boolean delete(int mentorId) {
        String sql = "DELETE FROM mentors WHERE mentor_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, mentorId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error deleting mentor", e);
        }
        return false;
    }
    
    private Mentor mapResultSetToMentor(ResultSet rs) throws SQLException {
        Mentor mentor = new Mentor();
        mentor.setMentorId(rs.getInt("mentor_id"));
        mentor.setUserId(rs.getInt("user_id"));
        mentor.setFullName(rs.getString("full_name"));
        mentor.setEmail(rs.getString("email"));
        mentor.setSpecialization(rs.getString("specialization"));
        mentor.setOrganization(rs.getString("organization"));
        mentor.setPhoneNumber(rs.getString("phone_number"));
        mentor.setActiveProjectsCount(rs.getInt("active_projects_count"));
        mentor.setRegisteredAt(rs.getTimestamp("registered_at"));
        return mentor;
    }
}

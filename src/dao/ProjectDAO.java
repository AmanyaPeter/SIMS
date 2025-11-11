package dao;

import model.Project;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for Project operations
 */
public class ProjectDAO {
    private static final Logger LOGGER = Logger.getLogger(ProjectDAO.class.getName());
    
    public boolean create(Project project) {
        String sql = "INSERT INTO projects (student_id, project_name, description, project_type, " +
                     "initial_capital, current_revenue, status, mentor_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, project.getStudentId());
            stmt.setString(2, project.getProjectName());
            stmt.setString(3, project.getDescription());
            stmt.setString(4, project.getProjectType());
            stmt.setBigDecimal(5, project.getInitialCapital());
            stmt.setBigDecimal(6, project.getCurrentRevenue());
            stmt.setString(7, project.getStatus().getValue());
            if (project.getMentorId() != null) {
                stmt.setInt(8, project.getMentorId());
            } else {
                stmt.setNull(8, Types.INTEGER);
            }
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        project.setProjectId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error creating project", e);
        }
        return false;
    }
    
    public Project getById(int projectId) {
        String sql = "SELECT * FROM projects WHERE project_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, projectId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToProject(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting project by ID: " + projectId, e);
        }
        return null;
    }
    
    public List<Project> getByStudentId(int studentId) {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT * FROM projects WHERE student_id = ? ORDER BY start_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, studentId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    projects.add(mapResultSetToProject(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting projects by student ID: " + studentId, e);
        }
        return projects;
    }
    
    public List<Project> getAll() {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT * FROM projects ORDER BY start_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                projects.add(mapResultSetToProject(rs));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting all projects", e);
        }
        return projects;
    }
    
    public List<Project> getByStatus(String status) {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT * FROM projects WHERE status = ? ORDER BY start_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    projects.add(mapResultSetToProject(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting projects by status: " + status, e);
        }
        return projects;
    }
    
    public boolean update(Project project) {
        String sql = "UPDATE projects SET project_name = ?, description = ?, project_type = ?, " +
                     "initial_capital = ?, current_revenue = ?, status = ?, mentor_id = ? " +
                     "WHERE project_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, project.getProjectName());
            stmt.setString(2, project.getDescription());
            stmt.setString(3, project.getProjectType());
            stmt.setBigDecimal(4, project.getInitialCapital());
            stmt.setBigDecimal(5, project.getCurrentRevenue());
            stmt.setString(6, project.getStatus().getValue());
            if (project.getMentorId() != null) {
                stmt.setInt(7, project.getMentorId());
            } else {
                stmt.setNull(7, Types.INTEGER);
            }
            stmt.setInt(8, project.getProjectId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating project", e);
        }
        return false;
    }
    
    public boolean delete(int projectId) {
        String sql = "DELETE FROM projects WHERE project_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, projectId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error deleting project", e);
        }
        return false;
    }
    
    private Project mapResultSetToProject(ResultSet rs) throws SQLException {
        Project project = new Project();
        project.setProjectId(rs.getInt("project_id"));
        project.setStudentId(rs.getInt("student_id"));
        project.setProjectName(rs.getString("project_name"));
        project.setDescription(rs.getString("description"));
        project.setProjectType(rs.getString("project_type"));
        project.setInitialCapital(rs.getBigDecimal("initial_capital"));
        project.setCurrentRevenue(rs.getBigDecimal("current_revenue"));
        project.setStatus(Project.ProjectStatus.fromString(rs.getString("status")));
        project.setStartDate(rs.getTimestamp("start_date"));
        project.setLastUpdated(rs.getTimestamp("last_updated"));
        int mentorId = rs.getInt("mentor_id");
        project.setMentorId(rs.wasNull() ? null : mentorId);
        return project;
    }
}

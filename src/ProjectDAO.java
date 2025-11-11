import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for Project operations
 */
public class ProjectDAO {
    private static final Logger logger = Logger.getLogger(ProjectDAO.class.getName());
    
    /**
     * Create a new project
     * @param project Project object to create
     * @return true if successful, false otherwise
     */
    public boolean createProject(Project project) {
        String query = "INSERT INTO projects (student_id, project_name, description, file_path, file_name, file_size, submission_date, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, 
                project.getStudentId(),
                project.getProjectName(), 
                project.getDescription(),
                project.getFilePath(),
                project.getFileName(),
                project.getFileSize(),
                project.getSubmissionDate(),
                project.getStatus().getValue()
            );
            
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error creating project", e);
            return false;
        }
    }
    
    /**
     * Get project by ID
     * @param projectId Project ID
     * @return Project object or null if not found
     */
    public Project getProjectById(int projectId) {
        String query = "SELECT * FROM projects WHERE project_id = ?";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, projectId);
            if (rs.next()) {
                return mapResultSetToProject(rs);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting project by ID", e);
        }
        
        return null;
    }
    
    /**
     * Get all projects for a specific student
     * @param studentId Student ID
     * @return List of projects
     */
    public List<Project> getProjectsByStudentId(int studentId) {
        List<Project> projects = new ArrayList<>();
        String query = "SELECT * FROM projects WHERE student_id = ? ORDER BY submission_date DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, studentId);
            while (rs.next()) {
                projects.add(mapResultSetToProject(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting projects by student ID", e);
        }
        
        return projects;
    }
    
    /**
     * Get all projects (for admin view)
     * @return List of all projects
     */
    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        String query = "SELECT p.*, u.full_name as student_name FROM projects p " +
                      "JOIN users u ON p.student_id = u.user_id " +
                      "ORDER BY p.submission_date DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query);
            while (rs.next()) {
                Project project = mapResultSetToProject(rs);
                // You can add student name to project if needed
                projects.add(project);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting all projects", e);
        }
        
        return projects;
    }
    
    /**
     * Update project status
     * @param projectId Project ID
     * @param status New status
     * @return true if successful, false otherwise
     */
    public boolean updateProjectStatus(int projectId, Project.ProjectStatus status) {
        String query = "UPDATE projects SET status = ? WHERE project_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, status.getValue(), projectId);
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error updating project status", e);
            return false;
        }
    }
    
    /**
     * Update project grade and feedback
     * @param projectId Project ID
     * @param grade Project grade
     * @param feedback Project feedback
     * @return true if successful, false otherwise
     */
    public boolean updateProjectGrade(int projectId, java.math.BigDecimal grade, String feedback) {
        String query = "UPDATE projects SET grade = ?, feedback = ?, status = 'approved' WHERE project_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, grade, feedback, projectId);
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error updating project grade", e);
            return false;
        }
    }
    
    /**
     * Delete project
     * @param projectId Project ID
     * @return true if successful, false otherwise
     */
    public boolean deleteProject(int projectId) {
        String query = "DELETE FROM projects WHERE project_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, projectId);
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error deleting project", e);
            return false;
        }
    }
    
    /**
     * Get projects by status
     * @param status Project status
     * @return List of projects with specified status
     */
    public List<Project> getProjectsByStatus(Project.ProjectStatus status) {
        List<Project> projects = new ArrayList<>();
        String query = "SELECT * FROM projects WHERE status = ? ORDER BY submission_date DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, status.getValue());
            while (rs.next()) {
                projects.add(mapResultSetToProject(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting projects by status", e);
        }
        
        return projects;
    }
    
    /**
     * Map ResultSet to Project object
     * @param rs ResultSet
     * @return Project object
     * @throws SQLException if mapping fails
     */
    private Project mapResultSetToProject(ResultSet rs) throws SQLException {
        Project project = new Project();
        project.setProjectId(rs.getInt("project_id"));
        project.setStudentId(rs.getInt("student_id"));
        project.setProjectName(rs.getString("project_name"));
        project.setDescription(rs.getString("description"));
        project.setFilePath(rs.getString("file_path"));
        project.setFileName(rs.getString("file_name"));
        project.setFileSize(rs.getLong("file_size"));
        project.setSubmissionDate(rs.getTimestamp("submission_date"));
        project.setStatus(Project.ProjectStatus.fromString(rs.getString("status")));
        project.setGrade(rs.getBigDecimal("grade"));
        project.setFeedback(rs.getString("feedback"));
        return project;
    }
}

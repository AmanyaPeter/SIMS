package dao;

import model.Student;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for Student operations
 */
public class StudentDAO {
    private static final Logger LOGGER = Logger.getLogger(StudentDAO.class.getName());
    
    /**
     * Create a new student
     * @param student Student object
     * @return true if successful, false otherwise
     */
    public boolean create(Student student) {
        String sql = "INSERT INTO students (user_id, student_number, full_name, email, university, " +
                     "department, course, year_of_study, phone_number) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, student.getUserId());
            stmt.setString(2, student.getStudentNumber());
            stmt.setString(3, student.getFullName());
            stmt.setString(4, student.getEmail());
            stmt.setString(5, student.getUniversity());
            stmt.setString(6, student.getDepartment());
            stmt.setString(7, student.getCourse());
            stmt.setInt(8, student.getYearOfStudy());
            stmt.setString(9, student.getPhoneNumber());
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        student.setStudentId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error creating student", e);
        }
        
        return false;
    }
    
    /**
     * Get student by ID
     * @param studentId Student ID
     * @return Student object or null if not found
     */
    public Student getById(int studentId) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, studentId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToStudent(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting student by ID: " + studentId, e);
        }
        
        return null;
    }
    
    /**
     * Get student by user ID
     * @param userId User ID
     * @return Student object or null if not found
     */
    public Student getByUserId(int userId) {
        String sql = "SELECT * FROM students WHERE user_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToStudent(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting student by user ID: " + userId, e);
        }
        
        return null;
    }
    
    /**
     * Get student by student number
     * @param studentNumber Student number
     * @return Student object or null if not found
     */
    public Student getByStudentNumber(String studentNumber) {
        String sql = "SELECT * FROM students WHERE student_number = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentNumber);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToStudent(rs);
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting student by number: " + studentNumber, e);
        }
        
        return null;
    }
    
    /**
     * Update student information
     * @param student Student object with updated information
     * @return true if successful, false otherwise
     */
    public boolean update(Student student) {
        String sql = "UPDATE students SET full_name = ?, email = ?, university = ?, " +
                     "department = ?, course = ?, year_of_study = ?, phone_number = ? " +
                     "WHERE student_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, student.getFullName());
            stmt.setString(2, student.getEmail());
            stmt.setString(3, student.getUniversity());
            stmt.setString(4, student.getDepartment());
            stmt.setString(5, student.getCourse());
            stmt.setInt(6, student.getYearOfStudy());
            stmt.setString(7, student.getPhoneNumber());
            stmt.setInt(8, student.getStudentId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error updating student", e);
        }
        
        return false;
    }
    
    /**
     * Delete student
     * @param studentId Student ID
     * @return true if successful, false otherwise
     */
    public boolean delete(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, studentId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error deleting student", e);
        }
        
        return false;
    }
    
    /**
     * Get all students
     * @return List of students
     */
    public List<Student> getAll() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY registered_at DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting all students", e);
        }
        
        return students;
    }
    
    /**
     * Get students by university
     * @param university University name
     * @return List of students
     */
    public List<Student> getByUniversity(String university) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE university = ? ORDER BY full_name";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, university);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    students.add(mapResultSetToStudent(rs));
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error getting students by university: " + university, e);
        }
        
        return students;
    }
    
    /**
     * Check if student number exists
     * @param studentNumber Student number to check
     * @return true if exists, false otherwise
     */
    public boolean studentNumberExists(String studentNumber) {
        String sql = "SELECT COUNT(*) FROM students WHERE student_number = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentNumber);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error checking student number existence", e);
        }
        
        return false;
    }
    
    /**
     * Map ResultSet to Student object
     * @param rs ResultSet
     * @return Student object
     * @throws SQLException if mapping fails
     */
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setStudentId(rs.getInt("student_id"));
        student.setUserId(rs.getInt("user_id"));
        student.setStudentNumber(rs.getString("student_number"));
        student.setFullName(rs.getString("full_name"));
        student.setEmail(rs.getString("email"));
        student.setUniversity(rs.getString("university"));
        student.setDepartment(rs.getString("department"));
        student.setCourse(rs.getString("course"));
        student.setYearOfStudy(rs.getInt("year_of_study"));
        student.setPhoneNumber(rs.getString("phone_number"));
        student.setRegisteredAt(rs.getTimestamp("registered_at"));
        return student;
    }
}

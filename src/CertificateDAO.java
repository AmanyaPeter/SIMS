import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Data Access Object for Certificate operations
 */
public class CertificateDAO {
    private static final Logger logger = Logger.getLogger(CertificateDAO.class.getName());
    
    /**
     * Create a new certificate
     * @param certificate Certificate object to create
     * @return true if successful, false otherwise
     */
    public boolean createCertificate(Certificate certificate) {
        String query = "INSERT INTO certificates (student_id, certificate_name, certificate_type, issued_date, file_path, is_downloaded) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, 
                certificate.getStudentId(),
                certificate.getCertificateName(), 
                certificate.getCertificateType().getValue(),
                certificate.getIssuedDate(),
                certificate.getFilePath(),
                certificate.isDownloaded()
            );
            
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error creating certificate", e);
            return false;
        }
    }
    
    /**
     * Get certificate by ID
     * @param certificateId Certificate ID
     * @return Certificate object or null if not found
     */
    public Certificate getCertificateById(int certificateId) {
        String query = "SELECT * FROM certificates WHERE certificate_id = ?";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, certificateId);
            if (rs.next()) {
                return mapResultSetToCertificate(rs);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting certificate by ID", e);
        }
        
        return null;
    }
    
    /**
     * Get all certificates for a specific student
     * @param studentId Student ID
     * @return List of certificates
     */
    public List<Certificate> getCertificatesByStudentId(int studentId) {
        List<Certificate> certificates = new ArrayList<>();
        String query = "SELECT * FROM certificates WHERE student_id = ? ORDER BY issued_date DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, studentId);
            while (rs.next()) {
                certificates.add(mapResultSetToCertificate(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting certificates by student ID", e);
        }
        
        return certificates;
    }
    
    /**
     * Get all certificates (for admin view)
     * @return List of all certificates
     */
    public List<Certificate> getAllCertificates() {
        List<Certificate> certificates = new ArrayList<>();
        String query = "SELECT c.*, u.full_name as student_name FROM certificates c " +
                      "JOIN users u ON c.student_id = u.user_id " +
                      "ORDER BY c.issued_date DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query);
            while (rs.next()) {
                certificates.add(mapResultSetToCertificate(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting all certificates", e);
        }
        
        return certificates;
    }
    
    /**
     * Mark certificate as downloaded
     * @param certificateId Certificate ID
     * @return true if successful, false otherwise
     */
    public boolean markAsDownloaded(int certificateId) {
        String query = "UPDATE certificates SET is_downloaded = TRUE WHERE certificate_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, certificateId);
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error marking certificate as downloaded", e);
            return false;
        }
    }
    
    /**
     * Delete certificate
     * @param certificateId Certificate ID
     * @return true if successful, false otherwise
     */
    public boolean deleteCertificate(int certificateId) {
        String query = "DELETE FROM certificates WHERE certificate_id = ?";
        
        try {
            int result = DatabaseConnection.executeUpdate(query, certificateId);
            return result > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error deleting certificate", e);
            return false;
        }
    }
    
    /**
     * Get certificates by type
     * @param certificateType Certificate type
     * @return List of certificates with specified type
     */
    public List<Certificate> getCertificatesByType(Certificate.CertificateType certificateType) {
        List<Certificate> certificates = new ArrayList<>();
        String query = "SELECT * FROM certificates WHERE certificate_type = ? ORDER BY issued_date DESC";
        
        try {
            ResultSet rs = DatabaseConnection.executeQuery(query, certificateType.getValue());
            while (rs.next()) {
                certificates.add(mapResultSetToCertificate(rs));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting certificates by type", e);
        }
        
        return certificates;
    }
    
    /**
     * Map ResultSet to Certificate object
     * @param rs ResultSet
     * @return Certificate object
     * @throws SQLException if mapping fails
     */
    private Certificate mapResultSetToCertificate(ResultSet rs) throws SQLException {
        Certificate certificate = new Certificate();
        certificate.setCertificateId(rs.getInt("certificate_id"));
        certificate.setStudentId(rs.getInt("student_id"));
        certificate.setCertificateName(rs.getString("certificate_name"));
        certificate.setCertificateType(Certificate.CertificateType.fromString(rs.getString("certificate_type")));
        certificate.setIssuedDate(rs.getTimestamp("issued_date"));
        certificate.setFilePath(rs.getString("file_path"));
        certificate.setDownloaded(rs.getBoolean("is_downloaded"));
        return certificate;
    }
}

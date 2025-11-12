package sims.dao;

import sims.model.Certificate;
import sims.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Certificate operations.
 * This class is responsible for all database interactions related to Certificates.
 * It references queries from queries.sql and is a non-executing, safe class.
 */
public class CertificateDAO {

    /**
     * Retrieves certificate information for a given student ID.
     * This method references the 'Get Certificate Info by Student ID' query from queries.sql.
     * @param studentId The ID of the student.
     * @return a Certificate object containing the certificate information.
     */
    public Certificate getCertificateInfoByStudentId(int studentId) {
        // Query ref: queries.sql -> 'Get Certificate Info by Student ID'
        String query = "SELECT u.username, up.first_name, up.last_name, s.student_number, s.course, s.year_of_study, p.title AS project_title, p.description AS project_description, t.track_name, e.event_name, e.event_date, e.location AS event_location, c.issue_date, c.file_path AS certificate_file FROM Certificates c INNER JOIN Users u ON c.user_id = u.user_id INNER JOIN UserProfiles up ON u.user_id = up.user_id INNER JOIN Students s ON u.user_id = s.user_id LEFT JOIN Project p ON p.team_id = (SELECT tm.team_id FROM TeamMembers tm WHERE tm.student_id = s.student_id LIMIT 1) LEFT JOIN Teams te ON te.team_id = p.team_id LEFT JOIN Tracks t ON t.track_id = p.track_id INNER JOIN Events e ON c.event_id = e.event_id WHERE s.student_id = ?";
        Certificate certificate = null;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    certificate = mapResultSetToCertificate(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return certificate;
    }

    /**
     * Retrieves all certificates from the database.
     * This method references the 'SELECT * FROM Certificates' query from queries.sql.
     * @return a list of Certificate objects.
     */
    public List<Certificate> getAllCertificates() {
        // Query ref: queries.sql -> 'Certificates'
        String query = "SELECT * FROM Certificates";
        List<Certificate> certificates = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                certificates.add(mapResultSetToCertificate(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return certificates;
    }

    /**
     * Inserts a new certificate into the database.
     * This method references the 'Insert' query for Certificates from queries.sql.
     * @param certificate The Certificate object to be created.
     * @return true if the certificate was created successfully, false otherwise.
     */
    public boolean createCertificate(sims.model.Certificate certificate) {
        // Query ref: queries.sql -> 'Certificates'
        String query = "INSERT INTO Certificates (user_id, event_id, issue_date, file_path) VALUES (?, ?, ?, ?)";
        try {
            int result = DatabaseConnection.executeUpdate(query,
                certificate.getUserId(),
                certificate.getEventId(),
                certificate.getIssueDate(),
                certificate.getFilePath()
            );
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Maps a ResultSet to a Certificate object.
     * This is a helper method to avoid code duplication.
     * @param rs The ResultSet to map.
     * @return A Certificate object.
     * @throws SQLException if a database error occurs.
     */
    private Certificate mapResultSetToCertificate(ResultSet rs) throws SQLException {
        Certificate certificate = new Certificate();
        certificate.setCertificateId(rs.getInt("certificate_id"));
        certificate.setUserId(rs.getInt("user_id"));
        certificate.setEventId(rs.getInt("event_id"));
        certificate.setIssueDate(rs.getDate("issue_date"));
        certificate.setFilePath(rs.getString("file_path"));
        return certificate;
    }
}

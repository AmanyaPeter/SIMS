package sims.util;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Database connection utility class for SIMS2
 * Handles database connections, queries, and provides security
 */
public class DatabaseConnection {
    private static final Logger logger = Logger.getLogger(DatabaseConnection.class.getName());
    
    // Database configuration
    private static final String DB_URL = "jdbc:mysql://localhost:3306/sims2_db";
    private static final String DB_USERNAME = "username";
    private static final String DB_PASSWORD = "password"; // 
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
    
    private static Connection connection = null;
    
    /**
     * Get database connection
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName(DRIVER_CLASS);
                connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                logger.info("Database connection established successfully");
            }
        } catch (ClassNotFoundException e) {
            logger.log(Level.SEVERE, "MySQL JDBC Driver not found", e);
            throw new SQLException("Database driver not found", e);
        }
        return connection;
    }
    
    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                logger.info("Database connection closed");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error closing database connection", e);
        }
    }
    
    /**
     * Execute a prepared statement safely
     * @param query SQL query with placeholders
     * @param params Parameters for the query
     * @return ResultSet if SELECT query, null otherwise
     * @throws SQLException if query execution fails
     */
    public static ResultSet executeQuery(String query, Object... params) throws SQLException {
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(query);
        
        // Set parameters
        for (int i = 0; i < params.length; i++) {
            stmt.setObject(i + 1, params[i]);
        }
        
        return stmt.executeQuery();
    }
    
    /**
     * Execute an update/insert/delete statement safely
     * @param query SQL query with placeholders
     * @param params Parameters for the query
     * @return Number of affected rows
     * @throws SQLException if query execution fails
     */
    public static int executeUpdate(String query, Object... params) throws SQLException {
        Connection conn = getConnection();
        PreparedStatement stmt = conn.prepareStatement(query);
        
        // Set parameters
        for (int i = 0; i < params.length; i++) {
            stmt.setObject(i + 1, params[i]);
        }
        
        int result = stmt.executeUpdate();
        stmt.close();
        return result;
    }
    
    /**
     * Test database connection
     * @return true if connection successful, false otherwise
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database connection test failed", e);
            return false
                    ;
        }
    }

    /**
     * Closes the given ResultSet, PreparedStatement, and Connection.
     * @param rs The ResultSet to close.
     * @param ps The PreparedStatement to close.
     * @param conn The Connection to close.
     */
    public static void close(ResultSet rs, PreparedStatement ps, Connection conn) {
        try {
            if (rs != null) rs.close();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error closing ResultSet", e);
        }
        try {
            if (ps != null) ps.close();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error closing PreparedStatement", e);
        }
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error closing Connection", e);
        }
    }
}

import view.LoginView;
import util.DBConnection;

import javax.swing.*;
import java.util.logging.Logger;

/**
 * Main entry point for Uganda University Student Projects DBMS
 * Manages student income-generating activities at Makerere, MUST, and other universities
 */
public class UgandaProjectsApp {
    private static final Logger LOGGER = Logger.getLogger(UgandaProjectsApp.class.getName());
    
    public static void main(String[] args) {
        // Set system look and feel for native appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            LOGGER.warning("Could not set system look and feel: " + e.getMessage());
        }
        
        // Test database connection before launching UI
        if (!DBConnection.testConnection()) {
            JOptionPane.showMessageDialog(null,
                "Database connection failed!\n\n" +
                "Please ensure:\n" +
                "1. MySQL server is running\n" +
                "2. Database 'uganda_projects_db' exists\n" +
                "3. Run db/schema.sql to create tables\n" +
                "4. Check database credentials in DBConnection.java",
                "Database Connection Error",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        
        // Launch application on EDT (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            LoginView loginView = new LoginView();
            loginView.setVisible(true);
        });
        
        // Add shutdown hook to close database connection
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            LOGGER.info("Shutting down application...");
            DBConnection.closeConnection();
        }));
    }
}

import javax.swing.UIManager;

/**
 * Main entry point for SIMS2 - Student Information Management System
 * This class initializes the application and shows the login screen
 */
public class SIMS2 {

    public static void main(String[] args) {
        // Set system look and feel
        try {
           
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        // Test database connection
        if (!DatabaseConnection.testConnection()) {
            javax.swing.JOptionPane.showMessageDialog(null, 
                "Database connection failed!\n" +
                "Please ensure:\n" +
                "1. MySQL server is running\n" +
                "2. Database 'sims2_db' exists\n" +
                "3. Database credentials are correct in DatabaseConnection.java\n" +
                "4. MySQL JDBC driver is in classpath", 
                "Database Connection Error", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        
        // Show login screen
        javax.swing.SwingUtilities.invokeLater(() -> {
            LOGIN login = new LOGIN();
            login.setTitle("SIMS2 - Student Information Management System");
            login.setVisible(true);
            login.setLocationRelativeTo(null);
        });
    }
}

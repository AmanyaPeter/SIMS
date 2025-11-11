import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Admin Dashboard for SIMS2
 */
public class AdminDashboard extends JFrame {
    private JTabbedPane tabbedPane;
    private UserManagementPanel userManagementPanel;
    private ProjectManagementPanel projectManagementPanel;
    private CertificateManagementPanel certificateManagementPanel;
    private NotificationManagementPanel notificationManagementPanel;
    private SystemSettingsPanel systemSettingsPanel;
    
    public AdminDashboard() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    private void initializeComponents() {
        setTitle("Admin Dashboard - SIMS2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create panels
        userManagementPanel = new UserManagementPanel();
        projectManagementPanel = new ProjectManagementPanel();
        certificateManagementPanel = new CertificateManagementPanel();
        notificationManagementPanel = new NotificationManagementPanel();
        systemSettingsPanel = new SystemSettingsPanel();
        
        // Add panels to tabbed pane
        tabbedPane.addTab("User Management", userManagementPanel);
        tabbedPane.addTab("Project Management", projectManagementPanel);
        tabbedPane.addTab("Certificate Management", certificateManagementPanel);
        tabbedPane.addTab("Notifications", notificationManagementPanel);
        tabbedPane.addTab("System Settings", systemSettingsPanel);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Create header panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        
        // Add tabbed pane
        add(tabbedPane, BorderLayout.CENTER);
        
        // Create status bar
        JPanel statusPanel = createStatusPanel();
        add(statusPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(220, 53, 69));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Title
        JLabel titleLabel = new JLabel("SIMS2 - Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        // User info and logout
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setOpaque(false);
        
        JLabel userLabel = new JLabel("Welcome, " + SessionManager.getCurrentUserName());
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(108, 117, 125));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        
        userPanel.add(userLabel);
        userPanel.add(Box.createHorizontalStrut(10));
        userPanel.add(logoutButton);
        
        headerPanel.add(userPanel, BorderLayout.EAST);
        
        // Add logout action
        logoutButton.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to logout?", 
                "Logout Confirmation", 
                JOptionPane.YES_NO_OPTION);
            
            if (result == JOptionPane.YES_OPTION) {
                SessionManager.logout();
                LOGIN login = new LOGIN();
                login.setVisible(true);
                login.setLocationRelativeTo(null);
                this.dispose();
            }
        });
        
        return headerPanel;
    }
    
    private JPanel createStatusPanel() {
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBorder(BorderFactory.createEtchedBorder());
        
        JLabel statusLabel = new JLabel("Status: Connected");
        statusLabel.setForeground(new Color(40, 167, 69));
        
        JLabel timeLabel = new JLabel("Time: " + java.time.LocalTime.now().toString().substring(0, 8));
        
        JLabel userTypeLabel = new JLabel("User Type: " + SessionManager.getCurrentUser().getUserType().toString());
        userTypeLabel.setForeground(new Color(220, 53, 69));
        
        statusPanel.add(statusLabel);
        statusPanel.add(Box.createHorizontalStrut(20));
        statusPanel.add(timeLabel);
        statusPanel.add(Box.createHorizontalStrut(20));
        statusPanel.add(userTypeLabel);
        
        return statusPanel;
    }
    
    private void setupEventHandlers() {
        // Add any global event handlers here
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new AdminDashboard().setVisible(true);
        });
    }
}

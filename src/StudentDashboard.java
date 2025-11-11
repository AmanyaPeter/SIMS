import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

/**
 * Student Dashboard for SIMS2
 */
public class StudentDashboard extends JFrame {
    private JTabbedPane tabbedPane;
    private ProjectUploadPanel projectUploadPanel;
    private CertificatesPanel certificatesPanel;
    private NotificationsPanel notificationsPanel;
    private ProfilePanel profilePanel;
    
    public StudentDashboard() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    private void initializeComponents() {
        setTitle("Student Dashboard - SIMS2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create panels
        projectUploadPanel = new ProjectUploadPanel();
        certificatesPanel = new CertificatesPanel();
        notificationsPanel = new NotificationsPanel();
        profilePanel = new ProfilePanel();
        
        // Add panels to tabbed pane
        tabbedPane.addTab("Project Upload", projectUploadPanel);
        tabbedPane.addTab("Certificates", certificatesPanel);
        tabbedPane.addTab("Notifications", notificationsPanel);
        tabbedPane.addTab("Profile", profilePanel);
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
        headerPanel.setBackground(new Color(51, 102, 204));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Title
        JLabel titleLabel = new JLabel("SIMS2 - Student Dashboard");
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
        logoutButton.setBackground(new Color(220, 53, 69));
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
        
        statusPanel.add(statusLabel);
        statusPanel.add(Box.createHorizontalStrut(20));
        statusPanel.add(timeLabel);
        
        return statusPanel;
    }
    
    private void setupEventHandlers() {
        // Add any global event handlers here
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
                new StudentDashboard().setVisible(true);
            }
        });
    }
}

package view;

import dao.*;
import model.*;
import util.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Mentor dashboard for viewing assigned projects
 */
public class MentorDashboard extends JFrame {
    private Mentor mentor;
    private JTabbedPane tabbedPane;
    
    public MentorDashboard(Mentor mentor) {
        this.mentor = mentor;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Mentor Dashboard - " + mentor.getFullName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Assigned Projects", createProjectsPanel());
        tabbedPane.addTab("My Profile", createProfilePanel());
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 193, 7));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        JLabel titleLabel = new JLabel("MENTOR DASHBOARD");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        
        JLabel userLabel = new JLabel(mentor.getFullName() + " - " + mentor.getSpecialization());
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> logout());
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(userLabel, BorderLayout.CENTER);
        panel.add(btnLogout, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createProjectsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel label = new JLabel("Assigned projects coming soon...");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(label, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createProfilePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        addProfileField(panel, gbc, 0, "Name:", mentor.getFullName());
        addProfileField(panel, gbc, 1, "Email:", mentor.getEmail());
        addProfileField(panel, gbc, 2, "Specialization:", mentor.getSpecialization());
        addProfileField(panel, gbc, 3, "Organization:", mentor.getOrganization());
        addProfileField(panel, gbc, 4, "Phone:", mentor.getPhoneNumber());
        addProfileField(panel, gbc, 5, "Active Projects:", String.valueOf(mentor.getActiveProjectsCount()));
        
        return panel;
    }
    
    private void addProfileField(JPanel panel, GridBagConstraints gbc, int row, String label, String value) {
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel(label), gbc);
        
        gbc.gridx = 1; gbc.gridy = row;
        JLabel valueLabel = new JLabel(value != null ? value : "N/A");
        valueLabel.setFont(valueLabel.getFont().deriveFont(Font.BOLD));
        panel.add(valueLabel, gbc);
    }
    
    private void logout() {
        int result = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            SessionManager.logout();
            dispose();
            new LoginView().setVisible(true);
        }
    }
}

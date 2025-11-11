import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * System Settings Panel for Admin Dashboard
 */
public class SystemSettingsPanel extends JPanel {
    private JTextField txtSystemName;
    private JTextField txtMaxFileSize;
    private JTextField txtAllowedFileTypes;
    private JButton btnSaveSettings;
    private JButton btnResetSettings;
    
    public SystemSettingsPanel() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadSettings();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("System Settings");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(51, 102, 204));
        headerPanel.add(titleLabel);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Settings form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Configuration Settings"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // System Name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("System Name:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtSystemName = new JTextField(30);
        formPanel.add(txtSystemName, gbc);
        
        // Max File Size
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Max File Size (MB):"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtMaxFileSize = new JTextField(10);
        formPanel.add(txtMaxFileSize, gbc);
        
        // Allowed File Types
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Allowed File Types:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtAllowedFileTypes = new JTextField(30);
        formPanel.add(txtAllowedFileTypes, gbc);
        
        // Buttons
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        btnSaveSettings = new JButton("Save Settings");
        btnSaveSettings.setBackground(new Color(40, 167, 69));
        btnSaveSettings.setForeground(Color.WHITE);
        btnSaveSettings.setFocusPainted(false);
        btnSaveSettings.setPreferredSize(new Dimension(150, 35));
        buttonPanel.add(btnSaveSettings);
        
        btnResetSettings = new JButton("Reset to Default");
        btnResetSettings.setBackground(new Color(108, 117, 125));
        btnResetSettings.setForeground(Color.WHITE);
        btnResetSettings.setFocusPainted(false);
        btnResetSettings.setPreferredSize(new Dimension(150, 35));
        buttonPanel.add(btnResetSettings);
        
        formPanel.add(buttonPanel, gbc);
        
        add(formPanel, BorderLayout.CENTER);
        
        // Info panel
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(new Color(248, 249, 250));
        infoPanel.setBorder(BorderFactory.createTitledBorder("System Information"));
        
        JTextArea infoText = new JTextArea(8, 50);
        infoText.setEditable(false);
        infoText.setBackground(new Color(248, 249, 250));
        infoText.setText(
            "SIMS2 - Student Information Management System v2.0\n\n" +
            "Features:\n" +
            "• User Authentication & Authorization\n" +
            "• Project Upload & Management\n" +
            "• Certificate Generation\n" +
            "• Notification System\n" +
            "• Admin Dashboard\n" +
            "• Database Integration\n\n" +
            "Database: MySQL\n" +
            "Framework: Java Swing\n" +
            "Security: Password Hashing, SQL Injection Prevention"
        );
        
        JScrollPane infoScroll = new JScrollPane(infoText);
        infoPanel.add(infoScroll, BorderLayout.CENTER);
        
        add(infoPanel, BorderLayout.SOUTH);
    }
    
    private void setupLayout() {
        // Layout is already set in initializeComponents
    }
    
    private void setupEventHandlers() {
        btnSaveSettings.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveSettings();
            }
        });
        
        btnResetSettings.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetSettings();
            }
        });
    }
    
    private void loadSettings() {
        try {
            // Load default settings
            txtSystemName.setText("SIMS2 - Student Information Management System");
            txtMaxFileSize.setText("10");
            txtAllowedFileTypes.setText("pdf,doc,docx,txt,zip,rar");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading settings: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void saveSettings() {
        try {
            // Validate input
            if (txtSystemName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a system name", "Validation Error", JOptionPane.WARNING_MESSAGE);
                txtSystemName.requestFocus();
                return;
            }
            
            try {
                int maxFileSize = Integer.parseInt(txtMaxFileSize.getText().trim());
                if (maxFileSize <= 0) {
                    JOptionPane.showMessageDialog(this, "Max file size must be greater than 0", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    txtMaxFileSize.requestFocus();
                    return;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for max file size", "Validation Error", JOptionPane.WARNING_MESSAGE);
                txtMaxFileSize.requestFocus();
                return;
            }
            
            if (txtAllowedFileTypes.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter allowed file types", "Validation Error", JOptionPane.WARNING_MESSAGE);
                txtAllowedFileTypes.requestFocus();
                return;
            }
            
            // In a real implementation, you would save these settings to the database
            JOptionPane.showMessageDialog(this, "Settings saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving settings: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void resetSettings() {
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to reset all settings to default values?", 
            "Reset Settings", 
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            loadSettings();
            JOptionPane.showMessageDialog(this, "Settings reset to default values", "Reset Complete", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}

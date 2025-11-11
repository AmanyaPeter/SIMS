import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Profile Panel for Student Dashboard
 */
public class ProfilePanel extends JPanel {
    private JTextField txtFullName;
    private JTextField txtEmail;
    private JTextField txtUsername;
    private JPasswordField txtCurrentPassword;
    private JPasswordField txtNewPassword;
    private JPasswordField txtConfirmPassword;
    private JButton btnUpdateProfile;
    private JButton btnChangePassword;
    private JButton btnRefresh;
    
    public ProfilePanel() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadUserProfile();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("My Profile");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(51, 102, 204));
        headerPanel.add(titleLabel);
        
        btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(108, 117, 125));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        headerPanel.add(btnRefresh);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Profile Information Section
        JLabel profileLabel = new JLabel("Profile Information");
        profileLabel.setFont(new Font("Arial", Font.BOLD, 16));
        profileLabel.setForeground(new Color(51, 102, 204));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        contentPanel.add(profileLabel, gbc);
        
        // Full Name
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        contentPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtFullName = new JTextField(30);
        contentPanel.add(txtFullName, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        contentPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtEmail = new JTextField(30);
        contentPanel.add(txtEmail, gbc);
        
        // Username
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        contentPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtUsername = new JTextField(30);
        txtUsername.setEditable(false); // Username cannot be changed
        txtUsername.setBackground(new Color(240, 240, 240));
        contentPanel.add(txtUsername, gbc);
        
        // Update Profile Button
        gbc.gridx = 1; gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        btnUpdateProfile = new JButton("Update Profile");
        btnUpdateProfile.setBackground(new Color(40, 167, 69));
        btnUpdateProfile.setForeground(Color.WHITE);
        btnUpdateProfile.setFocusPainted(false);
        btnUpdateProfile.setPreferredSize(new Dimension(150, 35));
        contentPanel.add(btnUpdateProfile, gbc);
        
        // Password Change Section
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        JLabel passwordLabel = new JLabel("Change Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 16));
        passwordLabel.setForeground(new Color(51, 102, 204));
        contentPanel.add(passwordLabel, gbc);
        
        // Current Password
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 6;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        contentPanel.add(new JLabel("Current Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = 6;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtCurrentPassword = new JPasswordField(30);
        contentPanel.add(txtCurrentPassword, gbc);
        
        // New Password
        gbc.gridx = 0; gbc.gridy = 7;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        contentPanel.add(new JLabel("New Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = 7;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtNewPassword = new JPasswordField(30);
        contentPanel.add(txtNewPassword, gbc);
        
        // Confirm Password
        gbc.gridx = 0; gbc.gridy = 8;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        contentPanel.add(new JLabel("Confirm Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = 8;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtConfirmPassword = new JPasswordField(30);
        contentPanel.add(txtConfirmPassword, gbc);
        
        // Change Password Button
        gbc.gridx = 1; gbc.gridy = 9;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        btnChangePassword = new JButton("Change Password");
        btnChangePassword.setBackground(new Color(255, 193, 7));
        btnChangePassword.setForeground(Color.BLACK);
        btnChangePassword.setFocusPainted(false);
        btnChangePassword.setPreferredSize(new Dimension(150, 35));
        contentPanel.add(btnChangePassword, gbc);
        
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private void setupLayout() {
        // Layout is already set in initializeComponents
    }
    
    private void setupEventHandlers() {
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadUserProfile();
            }
        });
        
        btnUpdateProfile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateProfile();
            }
        });
        
        btnChangePassword.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changePassword();
            }
        });
    }
    
    private void loadUserProfile() {
        try {
            User currentUser = SessionManager.getCurrentUser();
            if (currentUser != null) {
                txtFullName.setText(currentUser.getFullName());
                txtEmail.setText(currentUser.getEmail());
                txtUsername.setText(currentUser.getUsername());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading profile: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateProfile() {
        // Validate input
        if (txtFullName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your full name", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtFullName.requestFocus();
            return;
        }
        
        if (txtEmail.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your email address", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtEmail.requestFocus();
            return;
        }
        
        // Validate email format
        String email = txtEmail.getText().trim();
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtEmail.requestFocus();
            return;
        }
        
        try {
            User currentUser = SessionManager.getCurrentUser();
            if (currentUser != null) {
                // Check if email is being changed and if it already exists
                if (!email.equals(currentUser.getEmail())) {
                    UserDAO userDAO = new UserDAO();
                    if (userDAO.emailExists(email)) {
                        JOptionPane.showMessageDialog(this, "This email address is already in use", "Email Exists", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }
                
                // Update user information
                currentUser.setFullName(txtFullName.getText().trim());
                currentUser.setEmail(email);
                
                UserDAO userDAO = new UserDAO();
                if (userDAO.updateUser(currentUser)) {
                    JOptionPane.showMessageDialog(this, "Profile updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    SessionManager.setCurrentUser(currentUser); // Update session
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update profile. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating profile: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void changePassword() {
        // Validate input
        if (txtCurrentPassword.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Please enter your current password", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtCurrentPassword.requestFocus();
            return;
        }
        
        if (txtNewPassword.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Please enter a new password", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtNewPassword.requestFocus();
            return;
        }
        
        if (txtConfirmPassword.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Please confirm your new password", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtConfirmPassword.requestFocus();
            return;
        }
        
        String newPassword = new String(txtNewPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());
        
        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "New password and confirmation do not match", "Password Mismatch", JOptionPane.WARNING_MESSAGE);
            txtConfirmPassword.requestFocus();
            return;
        }
        
        // Validate password length
        PasswordUtils.PasswordValidationResult validation = PasswordUtils.validatePassword(newPassword);
        if (!validation.isValid()) {
            JOptionPane.showMessageDialog(this, validation.getMessage(), "Password Validation Error", JOptionPane.WARNING_MESSAGE);
            txtNewPassword.requestFocus();
            return;
        }
        
        try {
            User currentUser = SessionManager.getCurrentUser();
            if (currentUser != null) {
                // Verify current password
                String currentPassword = new String(txtCurrentPassword.getPassword());
                UserDAO userDAO = new UserDAO();
                User user = userDAO.authenticateUser(currentUser.getUsername(), currentPassword);
                
                if (user == null) {
                    JOptionPane.showMessageDialog(this, "Current password is incorrect", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
                    txtCurrentPassword.requestFocus();
                    return;
                }
                
                // Update password with plain text
                if (userDAO.updatePassword(currentUser.getUserId(), newPassword)) {
                    JOptionPane.showMessageDialog(this, "Password changed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Clear password fields
                    txtCurrentPassword.setText("");
                    txtNewPassword.setText("");
                    txtConfirmPassword.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to change password. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error changing password: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

package ui;

import network.NetworkClient;
import network.Request;
import network.Response;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;

public class LoginDialog extends JDialog {
    private final NetworkClient networkClient;
    private boolean loggedIn = false;
    
    private JTextField usernameField;
    private JPasswordField passwordField;
    
    public LoginDialog(Frame parent, NetworkClient networkClient) {
        super(parent, "Login", true);
        this.networkClient = networkClient;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new GridBagLayout());
        setSize(300, 200);
        setLocationRelativeTo(getParent());
        setResizable(false);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Username:"), gbc);
        
        gbc.gridx = 1;
        usernameField = new JTextField(15);
        add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        add(passwordField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(this::handleLogin);
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        
        buttonPanel.add(loginButton);
        buttonPanel.add(cancelButton);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        add(buttonPanel, gbc);
        
        // Make Enter key trigger login
        getRootPane().setDefaultButton(loginButton);
    }
    
    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter both username and password",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Connect to server
            networkClient.connect();
            
            // Create and send login request
            Request request = new Request(Request.RequestType.LOGIN);
            request.setData("username", username);
            request.setData("password", password);
            
            Response response = networkClient.sendRequest(request);
            
            if (response.isSuccess()) {
                loggedIn = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Login failed: " + response.getMessage(),
                    "Authentication Failed",
                    JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
                passwordField.requestFocus();
            }
            
        } catch (IOException | ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this,
                "Error connecting to server: " + ex.getMessage(),
                "Connection Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public boolean isLoggedIn() {
        return loggedIn;
    }
}

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * User Management Panel for Admin Dashboard
 */
public class UserManagementPanel extends JPanel {
    private JTable tblUsers;
    private DefaultTableModel tableModel;
    private JButton btnRefresh;
    private JButton btnAddUser;
    private JButton btnEditUser;
    private JButton btnDeactivateUser;
    
    public UserManagementPanel() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadUsers();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("User Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(51, 102, 204));
        headerPanel.add(titleLabel);
        
        btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(108, 117, 125));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        headerPanel.add(btnRefresh);
        
        btnAddUser = new JButton("Add User");
        btnAddUser.setBackground(new Color(40, 167, 69));
        btnAddUser.setForeground(Color.WHITE);
        btnAddUser.setFocusPainted(false);
        headerPanel.add(btnAddUser);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Users table
        String[] columnNames = {"User ID", "Username", "Email", "Full Name", "User Type", "Created Date", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        tblUsers = new JTable(tableModel);
        tblUsers.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblUsers.getTableHeader().setReorderingAllowed(false);
        
        // Set column widths
        tblUsers.getColumnModel().getColumn(0).setPreferredWidth(60);
        tblUsers.getColumnModel().getColumn(1).setPreferredWidth(120);
        tblUsers.getColumnModel().getColumn(2).setPreferredWidth(200);
        tblUsers.getColumnModel().getColumn(3).setPreferredWidth(150);
        tblUsers.getColumnModel().getColumn(4).setPreferredWidth(80);
        tblUsers.getColumnModel().getColumn(5).setPreferredWidth(120);
        tblUsers.getColumnModel().getColumn(6).setPreferredWidth(80);
        
        JScrollPane tableScrollPane = new JScrollPane(tblUsers);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("All Users"));
        
        add(tableScrollPane, BorderLayout.CENTER);
        
        // Action buttons panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actionPanel.setBackground(Color.WHITE);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        btnEditUser = new JButton("Edit User");
        btnEditUser.setBackground(new Color(255, 193, 7));
        btnEditUser.setForeground(Color.BLACK);
        btnEditUser.setFocusPainted(false);
        btnEditUser.setEnabled(false);
        actionPanel.add(btnEditUser);
        
        btnDeactivateUser = new JButton("Deactivate User");
        btnDeactivateUser.setBackground(new Color(220, 53, 69));
        btnDeactivateUser.setForeground(Color.WHITE);
        btnDeactivateUser.setFocusPainted(false);
        btnDeactivateUser.setEnabled(false);
        actionPanel.add(btnDeactivateUser);
        
        add(actionPanel, BorderLayout.SOUTH);
    }
    
    private void setupLayout() {
        // Layout is already set in initializeComponents
    }
    
    private void setupEventHandlers() {
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadUsers();
            }
        });
        
        btnAddUser.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddUserDialog();
            }
        });
        
        btnEditUser.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editSelectedUser();
            }
        });
        
        btnDeactivateUser.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deactivateSelectedUser();
            }
        });
        
        // Enable/disable buttons based on selection
        tblUsers.getSelectionModel().addListSelectionListener(e -> {
            boolean hasSelection = tblUsers.getSelectedRow() != -1;
            btnEditUser.setEnabled(hasSelection);
            btnDeactivateUser.setEnabled(hasSelection);
        });
    }
    
    private void loadUsers() {
        try {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // Load users from database
            UserDAO userDAO = new UserDAO();
            List<User> users = userDAO.getAllUsers();
            
            for (User user : users) {
                Object[] row = {
                    user.getUserId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getFullName(),
                    user.getUserType().toString(),
                    user.getCreatedAt().toString().substring(0, 10),
                    user.isActive() ? "Active" : "Inactive"
                };
                tableModel.addRow(row);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading users: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showAddUserDialog() {
        // Simple add user dialog
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Add New User", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JTextField txtUsername = new JTextField(20);
        panel.add(txtUsername, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JTextField txtEmail = new JTextField(20);
        panel.add(txtEmail, gbc);
        
        // Full Name
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JTextField txtFullName = new JTextField(20);
        panel.add(txtFullName, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JPasswordField txtPassword = new JPasswordField(20);
        panel.add(txtPassword, gbc);
        
        // User Type
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("User Type:"), gbc);
        gbc.gridx = 1; gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JComboBox<String> cmbUserType = new JComboBox<>(new String[]{"Student", "Teacher", "Admin"});
        panel.add(cmbUserType, gbc);
        
        // Buttons
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton btnSave = new JButton("Save");
        btnSave.setBackground(new Color(40, 167, 69));
        btnSave.setForeground(Color.WHITE);
        btnSave.addActionListener(e -> {
            // Validate and save user
            if (txtUsername.getText().trim().isEmpty() || txtEmail.getText().trim().isEmpty() || 
                txtFullName.getText().trim().isEmpty() || txtPassword.getPassword().length == 0) {
                JOptionPane.showMessageDialog(dialog, "Please fill in all fields", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            try {
                UserDAO userDAO = new UserDAO();
                String password = new String(txtPassword.getPassword());
                User newUser = new User(txtUsername.getText().trim(), txtEmail.getText().trim(), 
                    password, txtFullName.getText().trim(), 
                    User.UserType.fromString(cmbUserType.getSelectedItem().toString()));
                
                if (userDAO.createUser(newUser)) {
                    JOptionPane.showMessageDialog(dialog, "User created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    loadUsers();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to create user", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error creating user: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        panel.add(buttonPanel, gbc);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void editSelectedUser() {
        int selectedRow = tblUsers.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to edit", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // For now, just show a message
        JOptionPane.showMessageDialog(this, "Edit user functionality will be implemented in the next version", "Feature Coming Soon", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deactivateSelectedUser() {
        int selectedRow = tblUsers.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to deactivate", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int userId = (Integer) tblUsers.getValueAt(selectedRow, 0);
        String username = (String) tblUsers.getValueAt(selectedRow, 1);
        
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to deactivate user '" + username + "'?", 
            "Deactivate User", 
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            try {
                UserDAO userDAO = new UserDAO();
                if (userDAO.deactivateUser(userId)) {
                    JOptionPane.showMessageDialog(this, "User deactivated successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadUsers();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to deactivate user", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error deactivating user: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

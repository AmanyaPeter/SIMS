import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Notification Management Panel for Admin Dashboard
 */
public class NotificationManagementPanel extends JPanel {
    private JTable tblNotifications;
    private DefaultTableModel tableModel;
    private JButton btnRefresh;
    private JButton btnSendNotification;
    
    public NotificationManagementPanel() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadNotifications();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Notification Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(51, 102, 204));
        headerPanel.add(titleLabel);
        
        btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(108, 117, 125));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        headerPanel.add(btnRefresh);
        
        btnSendNotification = new JButton("Send Notification");
        btnSendNotification.setBackground(new Color(40, 167, 69));
        btnSendNotification.setForeground(Color.WHITE);
        btnSendNotification.setFocusPainted(false);
        headerPanel.add(btnSendNotification);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Notifications table
        String[] columnNames = {"Notification ID", "User", "Title", "Type", "Created Date", "Read"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        tblNotifications = new JTable(tableModel);
        tblNotifications.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblNotifications.getTableHeader().setReorderingAllowed(false);
        
        // Set column widths
        tblNotifications.getColumnModel().getColumn(0).setPreferredWidth(80);
        tblNotifications.getColumnModel().getColumn(1).setPreferredWidth(120);
        tblNotifications.getColumnModel().getColumn(2).setPreferredWidth(200);
        tblNotifications.getColumnModel().getColumn(3).setPreferredWidth(80);
        tblNotifications.getColumnModel().getColumn(4).setPreferredWidth(120);
        tblNotifications.getColumnModel().getColumn(5).setPreferredWidth(60);
        
        JScrollPane tableScrollPane = new JScrollPane(tblNotifications);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("All Notifications"));
        
        add(tableScrollPane, BorderLayout.CENTER);
    }
    
    private void setupLayout() {
        // Layout is already set in initializeComponents
    }
    
    private void setupEventHandlers() {
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadNotifications();
            }
        });
        
        btnSendNotification.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showSendNotificationDialog();
            }
        });
    }
    
    private void loadNotifications() {
        try {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // Load notifications from database
            NotificationDAO notificationDAO = new NotificationDAO();
            List<Notification> notifications = notificationDAO.getAllNotifications();
            
            for (Notification notification : notifications) {
                // Get user name (simplified - in real implementation, you'd join with users table)
                String userName = "User " + notification.getUserId();
                
                Object[] row = {
                    notification.getNotificationId(),
                    userName,
                    notification.getTitle(),
                    notification.getNotificationType().toString().toUpperCase(),
                    notification.getCreatedAt().toString().substring(0, 19),
                    notification.isRead() ? "Yes" : "No"
                };
                tableModel.addRow(row);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading notifications: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showSendNotificationDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Send Notification", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // User ID
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("User ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JTextField txtUserId = new JTextField(10);
        panel.add(txtUserId, gbc);
        
        // Title
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JTextField txtTitle = new JTextField(20);
        panel.add(txtTitle, gbc);
        
        // Message
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Message:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        JTextArea txtMessage = new JTextArea(5, 20);
        txtMessage.setLineWrap(true);
        txtMessage.setWrapStyleWord(true);
        JScrollPane messageScroll = new JScrollPane(txtMessage);
        panel.add(messageScroll, gbc);
        
        // Type
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.weighty = 0;
        panel.add(new JLabel("Type:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JComboBox<String> cmbType = new JComboBox<>(new String[]{"Info", "Warning", "Success", "Error"});
        panel.add(cmbType, gbc);
        
        // Buttons
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton btnSend = new JButton("Send");
        btnSend.setBackground(new Color(40, 167, 69));
        btnSend.setForeground(Color.WHITE);
        btnSend.addActionListener(e -> {
            try {
                int userId = Integer.parseInt(txtUserId.getText().trim());
                String title = txtTitle.getText().trim();
                String message = txtMessage.getText().trim();
                
                if (title.isEmpty() || message.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please fill in all fields", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                NotificationDAO notificationDAO = new NotificationDAO();
                Notification notification = new Notification(userId, title, message, 
                    Notification.NotificationType.fromString(cmbType.getSelectedItem().toString()));
                
                if (notificationDAO.createNotification(notification)) {
                    JOptionPane.showMessageDialog(dialog, "Notification sent successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    loadNotifications();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to send notification", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid user ID", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error sending notification: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(btnSend);
        buttonPanel.add(btnCancel);
        panel.add(buttonPanel, gbc);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
}

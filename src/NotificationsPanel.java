import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Notifications Panel for Student Dashboard
 */
public class NotificationsPanel extends JPanel {
    private JTable tblNotifications;
    private DefaultTableModel tableModel;
    private JButton btnMarkAsRead;
    private JButton btnRefresh;
    private JButton btnMarkAllAsRead;
    
    public NotificationsPanel() {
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
        
        JLabel titleLabel = new JLabel("Notifications");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(51, 102, 204));
        headerPanel.add(titleLabel);
        
        btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(108, 117, 125));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        headerPanel.add(btnRefresh);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Notifications table
        String[] columnNames = {"Title", "Message", "Type", "Date", "Read"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
            
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 4) return Boolean.class; // Read status column
                return String.class;
            }
        };
        
        tblNotifications = new JTable(tableModel);
        tblNotifications.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblNotifications.getTableHeader().setReorderingAllowed(false);
        
        // Set column widths
        tblNotifications.getColumnModel().getColumn(0).setPreferredWidth(150);
        tblNotifications.getColumnModel().getColumn(1).setPreferredWidth(300);
        tblNotifications.getColumnModel().getColumn(2).setPreferredWidth(80);
        tblNotifications.getColumnModel().getColumn(3).setPreferredWidth(120);
        tblNotifications.getColumnModel().getColumn(4).setPreferredWidth(60);
        
        // Color unread notifications
        tblNotifications.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                // Check if notification is unread
                Boolean isRead = (Boolean) table.getValueAt(row, 4);
                if (isRead != null && !isRead) {
                    c.setBackground(new Color(255, 248, 220)); // Light yellow for unread
                    c.setFont(c.getFont().deriveFont(Font.BOLD));
                } else {
                    c.setBackground(Color.WHITE);
                    c.setFont(c.getFont().deriveFont(Font.PLAIN));
                }
                
                return c;
            }
        });
        
        JScrollPane tableScrollPane = new JScrollPane(tblNotifications);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("Your Notifications"));
        
        add(tableScrollPane, BorderLayout.CENTER);
        
        // Action buttons panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actionPanel.setBackground(Color.WHITE);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        btnMarkAsRead = new JButton("Mark as Read");
        btnMarkAsRead.setBackground(new Color(40, 167, 69));
        btnMarkAsRead.setForeground(Color.WHITE);
        btnMarkAsRead.setFocusPainted(false);
        btnMarkAsRead.setEnabled(false);
        actionPanel.add(btnMarkAsRead);
        
        btnMarkAllAsRead = new JButton("Mark All as Read");
        btnMarkAllAsRead.setBackground(new Color(23, 162, 184));
        btnMarkAllAsRead.setForeground(Color.WHITE);
        btnMarkAllAsRead.setFocusPainted(false);
        actionPanel.add(btnMarkAllAsRead);
        
        add(actionPanel, BorderLayout.SOUTH);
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
        
        btnMarkAsRead.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                markSelectedAsRead();
            }
        });
        
        btnMarkAllAsRead.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                markAllAsRead();
            }
        });
        
        // Enable/disable mark as read button based on selection
        tblNotifications.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = tblNotifications.getSelectedRow();
            if (selectedRow != -1) {
                Boolean isRead = (Boolean) tblNotifications.getValueAt(selectedRow, 4);
                btnMarkAsRead.setEnabled(isRead != null && !isRead);
            } else {
                btnMarkAsRead.setEnabled(false);
            }
        });
    }
    
    private void loadNotifications() {
        try {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // Load notifications from database
            NotificationDAO notificationDAO = new NotificationDAO();
            List<Notification> notifications = notificationDAO.getNotificationsByUserId(SessionManager.getCurrentUserId());
            
            for (Notification notification : notifications) {
                Object[] row = {
                    notification.getTitle(),
                    notification.getMessage().length() > 50 ? 
                        notification.getMessage().substring(0, 50) + "..." : 
                        notification.getMessage(),
                    notification.getNotificationType().toString().toUpperCase(),
                    notification.getCreatedAt().toString().substring(0, 19),
                    notification.isRead()
                };
                tableModel.addRow(row);
            }
            
            if (notifications.isEmpty()) {
                Object[] row = {"No notifications available", "", "", "", false};
                tableModel.addRow(row);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading notifications: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void markSelectedAsRead() {
        int selectedRow = tblNotifications.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a notification to mark as read", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Get notification from database
            NotificationDAO notificationDAO = new NotificationDAO();
            List<Notification> notifications = notificationDAO.getNotificationsByUserId(SessionManager.getCurrentUserId());
            
            if (selectedRow < notifications.size()) {
                Notification notification = notifications.get(selectedRow);
                
                if (notificationDAO.markAsRead(notification.getNotificationId())) {
                    JOptionPane.showMessageDialog(this, "Notification marked as read", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadNotifications(); // Refresh the table
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to mark notification as read", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error marking notification as read: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void markAllAsRead() {
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to mark all notifications as read?", 
            "Mark All as Read", 
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            try {
                NotificationDAO notificationDAO = new NotificationDAO();
                if (notificationDAO.markAllAsRead(SessionManager.getCurrentUserId())) {
                    JOptionPane.showMessageDialog(this, "All notifications marked as read", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadNotifications(); // Refresh the table
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to mark all notifications as read", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error marking all notifications as read: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

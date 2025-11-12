import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import sims.dao.CertificateDAO;
import sims.model.Certificate;

/**
 * Certificate Management Panel for Admin Dashboard
 */
public class CertificateManagementPanel extends JPanel {
    private JTable tblCertificates;
    private DefaultTableModel tableModel;
    private JButton btnRefresh;
    private JButton btnGenerateCertificate;
    
    public CertificateManagementPanel() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadCertificates();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Certificate Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(51, 102, 204));
        headerPanel.add(titleLabel);
        
        btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(108, 117, 125));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        headerPanel.add(btnRefresh);
        
        btnGenerateCertificate = new JButton("Generate Certificate");
        btnGenerateCertificate.setBackground(new Color(40, 167, 69));
        btnGenerateCertificate.setForeground(Color.WHITE);
        btnGenerateCertificate.setFocusPainted(false);
        headerPanel.add(btnGenerateCertificate);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Certificates table
        String[] columnNames = {"Certificate ID", "Student", "Certificate Name", "Type", "Issued Date", "Downloaded"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        tblCertificates = new JTable(tableModel);
        tblCertificates.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblCertificates.getTableHeader().setReorderingAllowed(false);
        
        // Set column widths
        tblCertificates.getColumnModel().getColumn(0).setPreferredWidth(80);
        tblCertificates.getColumnModel().getColumn(1).setPreferredWidth(120);
        tblCertificates.getColumnModel().getColumn(2).setPreferredWidth(200);
        tblCertificates.getColumnModel().getColumn(3).setPreferredWidth(100);
        tblCertificates.getColumnModel().getColumn(4).setPreferredWidth(120);
        tblCertificates.getColumnModel().getColumn(5).setPreferredWidth(80);
        
        JScrollPane tableScrollPane = new JScrollPane(tblCertificates);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("All Certificates"));
        
        add(tableScrollPane, BorderLayout.CENTER);
    }
    
    private void setupLayout() {
        // Layout is already set in initializeComponents
    }
    
    private void setupEventHandlers() {
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadCertificates();
            }
        });
        
        btnGenerateCertificate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showGenerateCertificateDialog();
            }
        });
    }
    
    private void loadCertificates() {
        // --- Refactored to use CertificateDAO ---
        // Purpose: Load all certificates from the database and display them in the table.
        // Safety: Uses prepared statements via CertificateDAO.
        // Query Ref: 'SELECT * FROM Certificates' in queries.sql.

        try {
            tableModel.setRowCount(0);
            CertificateDAO certificateDAO = new CertificateDAO();
            List<Certificate> certificates = certificateDAO.getAllCertificates();
            for (Certificate certificate : certificates) {
                Object[] row = {
                    certificate.getCertificateId(),
                    certificate.getUserId(), // In a real app, you'd join to get user's name
                    certificate.getEventId(), // In a real app, you'd join to get event's name
                    certificate.getIssueDate(),
                    certificate.getFilePath()
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading certificates: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showGenerateCertificateDialog() {
        // --- Refactored to use CertificateDAO ---
        // Purpose: Show a dialog to generate a new certificate and save it to the database.
        // Safety: Uses prepared statements via CertificateDAO.
        // Query Ref: 'INSERT INTO Certificates' in queries.sql.

        JTextField userIdField = new JTextField(10);
        JTextField eventIdField = new JTextField(10);
        JTextField filePathField = new JTextField(10);

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("User ID:"));
        panel.add(userIdField);
        panel.add(new JLabel("Event ID:"));
        panel.add(eventIdField);
        panel.add(new JLabel("File Path:"));
        panel.add(filePathField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Generate Certificate",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                int userId = Integer.parseInt(userIdField.getText());
                int eventId = Integer.parseInt(eventIdField.getText());
                String filePath = filePathField.getText();

                if (filePath.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "File path cannot be empty.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                CertificateDAO certificateDAO = new CertificateDAO();
                Certificate certificate = new Certificate(userId, eventId, new java.sql.Date(System.currentTimeMillis()), filePath);

                if (certificateDAO.createCertificate(certificate)) {
                    JOptionPane.showMessageDialog(this, "Certificate generated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    loadCertificates();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to generate certificate.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid User ID or Event ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

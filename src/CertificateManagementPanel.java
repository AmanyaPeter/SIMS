import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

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
        try {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // Load certificates from database
            CertificateDAO certificateDAO = new CertificateDAO();
            List<Certificate> certificates = certificateDAO.getAllCertificates();
            
            for (Certificate certificate : certificates) {
                // Get student name (simplified - in real implementation, you'd join with users table)
                String studentName = "Student " + certificate.getStudentId();
                
                Object[] row = {
                    certificate.getCertificateId(),
                    studentName,
                    certificate.getCertificateName(),
                    certificate.getCertificateType().toString().replace("_", " "),
                    certificate.getIssuedDate().toString().substring(0, 10),
                    certificate.isDownloaded() ? "Yes" : "No"
                };
                tableModel.addRow(row);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading certificates: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void showGenerateCertificateDialog() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Generate Certificate", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Student ID
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Student ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JTextField txtStudentId = new JTextField(10);
        panel.add(txtStudentId, gbc);
        
        // Certificate Name
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Certificate Name:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JTextField txtCertificateName = new JTextField(20);
        panel.add(txtCertificateName, gbc);
        
        // Certificate Type
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Certificate Type:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JComboBox<String> cmbType = new JComboBox<>(new String[]{"Completion", "Achievement", "Participation"});
        panel.add(cmbType, gbc);
        
        // Buttons
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton btnGenerate = new JButton("Generate");
        btnGenerate.setBackground(new Color(40, 167, 69));
        btnGenerate.setForeground(Color.WHITE);
        btnGenerate.addActionListener(e -> {
            try {
                int studentId = Integer.parseInt(txtStudentId.getText().trim());
                String certificateName = txtCertificateName.getText().trim();
                
                if (certificateName.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Please enter a certificate name", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                CertificateDAO certificateDAO = new CertificateDAO();
                Certificate certificate = new Certificate(studentId, certificateName, 
                    Certificate.CertificateType.fromString(cmbType.getSelectedItem().toString()));
                
                if (certificateDAO.createCertificate(certificate)) {
                    JOptionPane.showMessageDialog(dialog, "Certificate generated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    loadCertificates();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to generate certificate", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid student ID", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error generating certificate: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(btnGenerate);
        buttonPanel.add(btnCancel);
        panel.add(buttonPanel, gbc);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
}

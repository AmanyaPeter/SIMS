import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Certificates Panel for Student Dashboard
 */
public class CertificatesPanel extends JPanel {
    private JTable tblCertificates;
    private DefaultTableModel tableModel;
    private JButton btnDownloadSelected;
    private JButton btnRefresh;
    
    public CertificatesPanel() {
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
        
        JLabel titleLabel = new JLabel("My Certificates");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(51, 102, 204));
        headerPanel.add(titleLabel);
        
        btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(108, 117, 125));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        headerPanel.add(btnRefresh);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Certificates table
        String[] columnNames = {"Certificate Name", "Type", "Issued Date", "Status", "Actions"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // Only actions column is editable
            }
        };
        
        tblCertificates = new JTable(tableModel);
        tblCertificates.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblCertificates.getTableHeader().setReorderingAllowed(false);
        
        // Set column widths
        tblCertificates.getColumnModel().getColumn(0).setPreferredWidth(200);
        tblCertificates.getColumnModel().getColumn(1).setPreferredWidth(120);
        tblCertificates.getColumnModel().getColumn(2).setPreferredWidth(120);
        tblCertificates.getColumnModel().getColumn(3).setPreferredWidth(100);
        tblCertificates.getColumnModel().getColumn(4).setPreferredWidth(100);
        
        JScrollPane tableScrollPane = new JScrollPane(tblCertificates);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("Available Certificates"));
        
        add(tableScrollPane, BorderLayout.CENTER);
        
        // Action buttons panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actionPanel.setBackground(Color.WHITE);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        btnDownloadSelected = new JButton("Download Selected");
        btnDownloadSelected.setBackground(new Color(40, 167, 69));
        btnDownloadSelected.setForeground(Color.WHITE);
        btnDownloadSelected.setFocusPainted(false);
        btnDownloadSelected.setEnabled(false);
        actionPanel.add(btnDownloadSelected);
        
        add(actionPanel, BorderLayout.SOUTH);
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
        
        btnDownloadSelected.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                downloadSelectedCertificate();
            }
        });
        
        // Enable/disable download button based on selection
        tblCertificates.getSelectionModel().addListSelectionListener(e -> {
            btnDownloadSelected.setEnabled(tblCertificates.getSelectedRow() != -1);
        });
    }
    
    private void loadCertificates() {
        try {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // Load certificates from database
            CertificateDAO certificateDAO = new CertificateDAO();
            List<Certificate> certificates = certificateDAO.getCertificatesByStudentId(SessionManager.getCurrentUserId());
            
            for (Certificate certificate : certificates) {
                Object[] row = {
                    certificate.getCertificateName(),
                    certificate.getCertificateType().toString().replace("_", " "),
                    certificate.getIssuedDate().toString().substring(0, 10),
                    certificate.isDownloaded() ? "Downloaded" : "Available",
                    "Download"
                };
                tableModel.addRow(row);
            }
            
            if (certificates.isEmpty()) {
                Object[] row = {"No certificates available", "", "", "", ""};
                tableModel.addRow(row);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading certificates: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void downloadSelectedCertificate() {
        int selectedRow = tblCertificates.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a certificate to download", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Get certificate from database
            CertificateDAO certificateDAO = new CertificateDAO();
            List<Certificate> certificates = certificateDAO.getCertificatesByStudentId(SessionManager.getCurrentUserId());
            
            if (selectedRow < certificates.size()) {
                Certificate certificate = certificates.get(selectedRow);
                
                // For now, just show a message. In a real implementation, you would:
                // 1. Generate the certificate PDF
                // 2. Open a file dialog for download location
                // 3. Save the file
                // 4. Mark as downloaded in database
                
                JOptionPane.showMessageDialog(this, 
                    "Certificate '" + certificate.getCertificateName() + "' would be downloaded.\n" +
                    "This feature requires PDF generation implementation.", 
                    "Download Certificate", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Mark as downloaded
                certificateDAO.markAsDownloaded(certificate.getCertificateId());
                
                // Refresh the table
                loadCertificates();
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error downloading certificate: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

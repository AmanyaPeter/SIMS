import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.Timestamp;
import java.util.List;

/**
 * Project Upload Panel for Student Dashboard
 */
public class ProjectUploadPanel extends JPanel {
    private JTextField txtProjectName;
    private JTextArea txtDescription;
    private JButton btnChooseFile;
    private JButton btnSubmit;
    private JTable tblPreviousUploads;
    private DefaultTableModel tableModel;
    private File selectedFile;
    private JLabel lblSelectedFile;
    
    public ProjectUploadPanel() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadPreviousUploads();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        
        // Project form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Upload New Project"));
        formPanel.setBackground(Color.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Project Name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Project Name:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        txtProjectName = new JTextField(30);
        formPanel.add(txtProjectName, gbc);
        
        // Description
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        txtDescription = new JTextArea(5, 30);
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
        JScrollPane descScrollPane = new JScrollPane(txtDescription);
        formPanel.add(descScrollPane, gbc);
        
        // File Selection
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.weighty = 0;
        formPanel.add(new JLabel("Select File:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JPanel filePanel = new JPanel(new BorderLayout());
        btnChooseFile = new JButton("Choose File");
        btnChooseFile.setBackground(new Color(51, 102, 204));
        btnChooseFile.setForeground(Color.WHITE);
        btnChooseFile.setFocusPainted(false);
        filePanel.add(btnChooseFile, BorderLayout.WEST);
        
        lblSelectedFile = new JLabel("No file selected");
        lblSelectedFile.setForeground(Color.GRAY);
        filePanel.add(lblSelectedFile, BorderLayout.CENTER);
        formPanel.add(filePanel, gbc);
        
        // Submit Button
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        btnSubmit = new JButton("Submit Project");
        btnSubmit.setBackground(new Color(40, 167, 69));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFocusPainted(false);
        btnSubmit.setPreferredSize(new Dimension(150, 35));
        formPanel.add(btnSubmit, gbc);
        
        add(formPanel, BorderLayout.NORTH);
        
        // Previous uploads table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Previous Uploads"));
        
        String[] columnNames = {"Project Name", "Description", "File Name", "Submission Date", "Status", "Grade"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        tblPreviousUploads = new JTable(tableModel);
        tblPreviousUploads.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblPreviousUploads.getTableHeader().setReorderingAllowed(false);
        
        // Set column widths
        tblPreviousUploads.getColumnModel().getColumn(0).setPreferredWidth(150);
        tblPreviousUploads.getColumnModel().getColumn(1).setPreferredWidth(200);
        tblPreviousUploads.getColumnModel().getColumn(2).setPreferredWidth(150);
        tblPreviousUploads.getColumnModel().getColumn(3).setPreferredWidth(120);
        tblPreviousUploads.getColumnModel().getColumn(4).setPreferredWidth(100);
        tblPreviousUploads.getColumnModel().getColumn(5).setPreferredWidth(80);
        
        JScrollPane tableScrollPane = new JScrollPane(tblPreviousUploads);
        tablePanel.add(tableScrollPane, BorderLayout.CENTER);
        
        add(tablePanel, BorderLayout.CENTER);
    }
    
    private void setupLayout() {
        // Layout is already set in initializeComponents
    }
    
    private void setupEventHandlers() {
        btnChooseFile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Select Project File");
                
                // Set file filter for common project file types
                fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
                    @Override
                    public boolean accept(File f) {
                        if (f.isDirectory()) return true;
                        String name = f.getName().toLowerCase();
                        return name.endsWith(".pdf") || name.endsWith(".doc") || 
                               name.endsWith(".docx") || name.endsWith(".txt") || 
                               name.endsWith(".zip") || name.endsWith(".rar");
                    }
                    
                    @Override
                    public String getDescription() {
                        return "Project Files (*.pdf, *.doc, *.docx, *.txt, *.zip, *.rar)";
                    }
                });
                
                int result = fileChooser.showOpenDialog(ProjectUploadPanel.this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    selectedFile = fileChooser.getSelectedFile();
                    lblSelectedFile.setText(selectedFile.getName());
                    lblSelectedFile.setForeground(Color.BLACK);
                }
            }
        });
        
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submitProject();
            }
        });
    }
    
    private void submitProject() {
        // Validate input
        if (txtProjectName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a project name", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtProjectName.requestFocus();
            return;
        }
        
        if (txtDescription.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a project description", "Validation Error", JOptionPane.WARNING_MESSAGE);
            txtDescription.requestFocus();
            return;
        }
        
        if (selectedFile == null) {
            JOptionPane.showMessageDialog(this, "Please select a file to upload", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Check file size (10MB limit)
        long fileSize = selectedFile.length();
        if (fileSize > 10 * 1024 * 1024) { // 10MB
            JOptionPane.showMessageDialog(this, "File size exceeds 10MB limit", "File Too Large", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            // Create uploads directory if it doesn't exist
            File uploadsDir = new File("uploads");
            if (!uploadsDir.exists()) {
                uploadsDir.mkdirs();
            }
            
            // Generate unique filename
            String timestamp = String.valueOf(System.currentTimeMillis());
            String fileExtension = getFileExtension(selectedFile.getName());
            String newFileName = SessionManager.getCurrentUserId() + "_" + timestamp + fileExtension;
            File destinationFile = new File(uploadsDir, newFileName);
            
            // Copy file to uploads directory
            Files.copy(selectedFile.toPath(), destinationFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            
            // Save project information to database
            ProjectDAO projectDAO = new ProjectDAO();
            Project project = new Project();
            project.setStudentId(SessionManager.getCurrentUserId());
            project.setProjectName(txtProjectName.getText().trim());
            project.setDescription(txtDescription.getText().trim());
            project.setFilePath(destinationFile.getAbsolutePath());
            project.setFileName(selectedFile.getName());
            project.setFileSize(fileSize);
            project.setSubmissionDate(new Timestamp(System.currentTimeMillis()));
            project.setStatus(Project.ProjectStatus.SUBMITTED);
            
            if (projectDAO.createProject(project)) {
                JOptionPane.showMessageDialog(this, "Project submitted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Clear form
                txtProjectName.setText("");
                txtDescription.setText("");
                selectedFile = null;
                lblSelectedFile.setText("No file selected");
                lblSelectedFile.setForeground(Color.GRAY);
                
                // Refresh table
                loadPreviousUploads();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to submit project. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An error occurred while submitting the project: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        return lastDotIndex > 0 ? fileName.substring(lastDotIndex) : "";
    }
    
    private void loadPreviousUploads() {
        try {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // Load projects from database
            ProjectDAO projectDAO = new ProjectDAO();
            List<Project> projects = projectDAO.getProjectsByStudentId(SessionManager.getCurrentUserId());
            
            for (Project project : projects) {
                Object[] row = {
                    project.getProjectName(),
                    project.getDescription().length() > 50 ? 
                        project.getDescription().substring(0, 50) + "..." : 
                        project.getDescription(),
                    project.getFileName(),
                    project.getSubmissionDate().toString().substring(0, 19),
                    project.getStatus().toString().replace("_", " "),
                    project.getGrade() != null ? project.getGrade().toString() : "N/A"
                };
                tableModel.addRow(row);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading previous uploads: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

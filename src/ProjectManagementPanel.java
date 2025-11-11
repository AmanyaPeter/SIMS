import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Project Management Panel for Admin Dashboard
 */
public class ProjectManagementPanel extends JPanel {
    private JTable tblProjects;
    private DefaultTableModel tableModel;
    private JButton btnRefresh;
    private JButton btnGradeProject;
    private JComboBox<String> cmbStatusFilter;
    
    public ProjectManagementPanel() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadProjects();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Header panel
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel titleLabel = new JLabel("Project Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(51, 102, 204));
        headerPanel.add(titleLabel);
        
        headerPanel.add(new JLabel("Filter by Status:"));
        cmbStatusFilter = new JComboBox<>(new String[]{"All", "Submitted", "Under Review", "Approved", "Rejected"});
        cmbStatusFilter.addActionListener(e -> loadProjects());
        headerPanel.add(cmbStatusFilter);
        
        btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(108, 117, 125));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        headerPanel.add(btnRefresh);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Projects table
        String[] columnNames = {"Project ID", "Student", "Project Name", "Submission Date", "Status", "Grade", "Actions"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        tblProjects = new JTable(tableModel);
        tblProjects.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblProjects.getTableHeader().setReorderingAllowed(false);
        
        // Set column widths
        tblProjects.getColumnModel().getColumn(0).setPreferredWidth(80);
        tblProjects.getColumnModel().getColumn(1).setPreferredWidth(120);
        tblProjects.getColumnModel().getColumn(2).setPreferredWidth(200);
        tblProjects.getColumnModel().getColumn(3).setPreferredWidth(120);
        tblProjects.getColumnModel().getColumn(4).setPreferredWidth(100);
        tblProjects.getColumnModel().getColumn(5).setPreferredWidth(80);
        tblProjects.getColumnModel().getColumn(6).setPreferredWidth(100);
        
        JScrollPane tableScrollPane = new JScrollPane(tblProjects);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("All Projects"));
        
        add(tableScrollPane, BorderLayout.CENTER);
        
        // Action buttons panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actionPanel.setBackground(Color.WHITE);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        btnGradeProject = new JButton("Grade Project");
        btnGradeProject.setBackground(new Color(40, 167, 69));
        btnGradeProject.setForeground(Color.WHITE);
        btnGradeProject.setFocusPainted(false);
        btnGradeProject.setEnabled(false);
        actionPanel.add(btnGradeProject);
        
        add(actionPanel, BorderLayout.SOUTH);
    }
    
    private void setupLayout() {
        // Layout is already set in initializeComponents
    }
    
    private void setupEventHandlers() {
        btnRefresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadProjects();
            }
        });
        
        btnGradeProject.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gradeSelectedProject();
            }
        });
        
        // Enable/disable grade button based on selection
        tblProjects.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = tblProjects.getSelectedRow();
            if (selectedRow != -1) {
                String status = (String) tblProjects.getValueAt(selectedRow, 4);
                btnGradeProject.setEnabled("Submitted".equals(status) || "Under Review".equals(status));
            } else {
                btnGradeProject.setEnabled(false);
            }
        });
    }
    
    private void loadProjects() {
        try {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // Load projects from database
            ProjectDAO projectDAO = new ProjectDAO();
            List<Project> projects = projectDAO.getAllProjects();
            
            // Filter by status if selected
            String statusFilter = (String) cmbStatusFilter.getSelectedItem();
            if (!"All".equals(statusFilter)) {
                projects = projects.stream()
                    .filter(p -> p.getStatus().toString().replace("_", " ").equalsIgnoreCase(statusFilter))
                    .collect(java.util.stream.Collectors.toList());
            }
            
            for (Project project : projects) {
                // Get student name (simplified - in real implementation, you'd join with users table)
                String studentName = "Student " + project.getStudentId();
                
                Object[] row = {
                    project.getProjectId(),
                    studentName,
                    project.getProjectName(),
                    project.getSubmissionDate().toString().substring(0, 10),
                    project.getStatus().toString().replace("_", " "),
                    project.getGrade() != null ? project.getGrade().toString() : "N/A",
                    "View Details"
                };
                tableModel.addRow(row);
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading projects: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void gradeSelectedProject() {
        int selectedRow = tblProjects.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a project to grade", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int projectId = (Integer) tblProjects.getValueAt(selectedRow, 0);
        String projectName = (String) tblProjects.getValueAt(selectedRow, 2);
        
        // Show grading dialog
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Grade Project: " + projectName, true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Grade
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Grade (0-100):"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        JTextField txtGrade = new JTextField(10);
        panel.add(txtGrade, gbc);
        
        // Feedback
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(new JLabel("Feedback:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        JTextArea txtFeedback = new JTextArea(5, 20);
        txtFeedback.setLineWrap(true);
        txtFeedback.setWrapStyleWord(true);
        JScrollPane feedbackScroll = new JScrollPane(txtFeedback);
        panel.add(feedbackScroll, gbc);
        
        // Buttons
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weighty = 0;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton btnSave = new JButton("Save Grade");
        btnSave.setBackground(new Color(40, 167, 69));
        btnSave.setForeground(Color.WHITE);
        btnSave.addActionListener(e -> {
            try {
                double grade = Double.parseDouble(txtGrade.getText().trim());
                if (grade < 0 || grade > 100) {
                    JOptionPane.showMessageDialog(dialog, "Grade must be between 0 and 100", "Invalid Grade", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                ProjectDAO projectDAO = new ProjectDAO();
                if (projectDAO.updateProjectGrade(projectId, new java.math.BigDecimal(grade), txtFeedback.getText().trim())) {
                    JOptionPane.showMessageDialog(dialog, "Project graded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    loadProjects();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to grade project", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid grade number", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error grading project: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
}

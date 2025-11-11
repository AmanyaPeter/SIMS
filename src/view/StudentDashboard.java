package view;

import dao.*;
import model.*;
import util.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * Student dashboard for managing own projects
 */
public class StudentDashboard extends JFrame {
    private Student student;
    private JTabbedPane tabbedPane;
    
    public StudentDashboard(Student student) {
        this.student = student;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Student Dashboard - " + student.getFullName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("My Projects", createProjectsPanel());
        tabbedPane.addTab("Add Project", createAddProjectPanel());
        tabbedPane.addTab("Income Reports", createReportsPanel());
        tabbedPane.addTab("My Profile", createProfilePanel());
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(40, 167, 69));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        JLabel titleLabel = new JLabel("STUDENT DASHBOARD");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel userLabel = new JLabel(student.getFullName() + " - " + student.getUniversity());
        userLabel.setForeground(Color.WHITE);
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> logout());
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(userLabel, BorderLayout.CENTER);
        panel.add(btnLogout, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createProjectsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"ID", "Project Name", "Type", "Capital (UGX)", "Revenue (UGX)", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(model);
        loadProjects(model);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRefresh = new JButton("Refresh");
        JButton btnEdit = new JButton("Edit Project");
        JButton btnDelete = new JButton("Delete Project");
        
        btnRefresh.addActionListener(e -> loadProjects(model));
        btnEdit.addActionListener(e -> editProject(table));
        btnDelete.addActionListener(e -> deleteProject(table, model));
        
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void loadProjects(DefaultTableModel model) {
        model.setRowCount(0);
        ProjectDAO dao = new ProjectDAO();
        List<Project> projects = dao.getByStudentId(student.getStudentId());
        
        for (Project p : projects) {
            model.addRow(new Object[]{
                p.getProjectId(),
                p.getProjectName(),
                p.getProjectType(),
                p.getInitialCapital(),
                p.getCurrentRevenue(),
                p.getStatus().getValue()
            });
        }
    }
    
    private JPanel createAddProjectPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField txtName = new JTextField(30);
        JTextArea txtDescription = new JTextArea(4, 30);
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
        
        String[] types = {"Business", "Tech", "Agriculture", "Freelance", "Crafts", "Other"};
        JComboBox<String> cmbType = new JComboBox<>(types);
        
        JTextField txtCapital = new JTextField(15);
        JButton btnSave = new JButton("Create Project");
        
        // Layout
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Project Name:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtName, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Description:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(txtDescription), gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Project Type:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(cmbType, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Initial Capital (UGX):"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtCapital, gbc);
        
        gbc.gridx = 1; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(btnSave, gbc);
        
        btnSave.addActionListener(e -> {
            if (txtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter project name", 
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            try {
                BigDecimal capital = new BigDecimal(txtCapital.getText().trim());
                
                Project project = new Project(
                    student.getStudentId(),
                    txtName.getText().trim(),
                    txtDescription.getText().trim(),
                    (String) cmbType.getSelectedItem(),
                    capital
                );
                
                ProjectDAO dao = new ProjectDAO();
                if (dao.create(project)) {
                    JOptionPane.showMessageDialog(this, "Project created successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    txtName.setText("");
                    txtDescription.setText("");
                    txtCapital.setText("");
                    tabbedPane.setSelectedIndex(0); // Switch to projects tab
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to create project",
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid capital amount",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        return panel;
    }
    
    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel label = new JLabel("Income reports coming soon...");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(label, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createProfilePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        addProfileField(panel, gbc, 0, "Name:", student.getFullName());
        addProfileField(panel, gbc, 1, "Student Number:", student.getStudentNumber());
        addProfileField(panel, gbc, 2, "Email:", student.getEmail());
        addProfileField(panel, gbc, 3, "University:", student.getUniversity());
        addProfileField(panel, gbc, 4, "Department:", student.getDepartment());
        addProfileField(panel, gbc, 5, "Course:", student.getCourse());
        addProfileField(panel, gbc, 6, "Year:", String.valueOf(student.getYearOfStudy()));
        
        return panel;
    }
    
    private void addProfileField(JPanel panel, GridBagConstraints gbc, int row, String label, String value) {
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel(label), gbc);
        
        gbc.gridx = 1; gbc.gridy = row;
        JLabel valueLabel = new JLabel(value != null ? value : "N/A");
        valueLabel.setFont(valueLabel.getFont().deriveFont(Font.BOLD));
        panel.add(valueLabel, gbc);
    }
    
    private void editProject(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a project to edit",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JOptionPane.showMessageDialog(this, "Edit functionality coming soon!",
            "Info", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deleteProject(JTable table, DefaultTableModel model) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a project to delete",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int projectId = (int) model.getValueAt(selectedRow, 0);
        
        int result = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this project?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            ProjectDAO dao = new ProjectDAO();
            if (dao.delete(projectId)) {
                JOptionPane.showMessageDialog(this, "Project deleted successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                loadProjects(model);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete project",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void logout() {
        int result = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            SessionManager.logout();
            dispose();
            new LoginView().setVisible(true);
        }
    }
}

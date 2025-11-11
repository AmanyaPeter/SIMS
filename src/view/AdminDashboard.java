package view;

import dao.*;
import model.*;
import util.SessionManager;
import report.ReportGenerator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * Admin dashboard for managing system
 */
public class AdminDashboard extends JFrame {
    private JTabbedPane tabbedPane;
    
    public AdminDashboard() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Admin Dashboard - Uganda Student Projects");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        tabbedPane = new JTabbedPane();
        
        // Add tabs
        tabbedPane.addTab("Overview", createOverviewPanel());
        tabbedPane.addTab("Students", createStudentsPanel());
        tabbedPane.addTab("Projects", createProjectsPanel());
        tabbedPane.addTab("Mentors", createMentorsPanel());
        tabbedPane.addTab("Reports", createReportsPanel());
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0, 123, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        JLabel titleLabel = new JLabel("ADMIN DASHBOARD");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel userLabel = new JLabel("User: " + SessionManager.getCurrentUserName());
        userLabel.setForeground(Color.WHITE);
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> logout());
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(userLabel, BorderLayout.CENTER);
        panel.add(btnLogout, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createOverviewPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        StudentDAO studentDAO = new StudentDAO();
        ProjectDAO projectDAO = new ProjectDAO();
        MentorDAO mentorDAO = new MentorDAO();
        
        int totalStudents = studentDAO.getAll().size();
        int totalProjects = projectDAO.getAll().size();
        int activeProjects = projectDAO.getByStatus("active").size();
        int totalMentors = mentorDAO.getAll().size();
        
        panel.add(createStatCard("Total Students", String.valueOf(totalStudents), new Color(40, 167, 69)));
        panel.add(createStatCard("Total Projects", String.valueOf(totalProjects), new Color(0, 123, 255)));
        panel.add(createStatCard("Active Projects", String.valueOf(activeProjects), new Color(255, 193, 7)));
        panel.add(createStatCard("Total Mentors", String.valueOf(totalMentors), new Color(220, 53, 69)));
        
        return panel;
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(color);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 36));
        valueLabel.setForeground(Color.WHITE);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(valueLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createStudentsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Table
        String[] columns = {"ID", "Student Number", "Name", "University", "Department", "Year"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(model);
        loadStudents(model);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> loadStudents(model));
        buttonPanel.add(btnRefresh);
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void loadStudents(DefaultTableModel model) {
        model.setRowCount(0);
        StudentDAO dao = new StudentDAO();
        List<Student> students = dao.getAll();
        
        for (Student s : students) {
            model.addRow(new Object[]{
                s.getStudentId(),
                s.getStudentNumber(),
                s.getFullName(),
                s.getUniversity(),
                s.getDepartment(),
                s.getYearOfStudy()
            });
        }
    }
    
    private JPanel createProjectsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"ID", "Project Name", "Student", "Type", "Revenue (UGX)", "Status"};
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
        btnRefresh.addActionListener(e -> loadProjects(model));
        buttonPanel.add(btnRefresh);
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void loadProjects(DefaultTableModel model) {
        model.setRowCount(0);
        ProjectDAO projectDAO = new ProjectDAO();
        StudentDAO studentDAO = new StudentDAO();
        
        List<Project> projects = projectDAO.getAll();
        for (Project p : projects) {
            Student student = studentDAO.getById(p.getStudentId());
            model.addRow(new Object[]{
                p.getProjectId(),
                p.getProjectName(),
                student != null ? student.getFullName() : "N/A",
                p.getProjectType(),
                p.getCurrentRevenue(),
                p.getStatus().getValue()
            });
        }
    }
    
    private JPanel createMentorsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"ID", "Name", "Email", "Specialization", "Organization", "Active Projects"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(model);
        loadMentors(model);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> loadMentors(model));
        buttonPanel.add(btnRefresh);
        
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void loadMentors(DefaultTableModel model) {
        model.setRowCount(0);
        MentorDAO dao = new MentorDAO();
        List<Mentor> mentors = dao.getAll();
        
        for (Mentor m : mentors) {
            model.addRow(new Object[]{
                m.getMentorId(),
                m.getFullName(),
                m.getEmail(),
                m.getSpecialization(),
                m.getOrganization(),
                m.getActiveProjectsCount()
            });
        }
    }
    
    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        JButton btnGenerateOverview = new JButton("Generate System Overview Report");
        JButton btnGenerateProjects = new JButton("Generate Projects Report");
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(btnGenerateOverview, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(btnGenerateProjects, gbc);
        
        btnGenerateOverview.addActionListener(e -> generateOverviewReport());
        btnGenerateProjects.addActionListener(e -> generateProjectsReport());
        
        panel.add(formPanel, BorderLayout.NORTH);
        
        return panel;
    }
    
    private void generateOverviewReport() {
        try {
            String filename = ReportGenerator.generateSystemOverviewReport();
            JOptionPane.showMessageDialog(this,
                "Report generated successfully!\nSaved as: " + filename,
                "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error generating report: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void generateProjectsReport() {
        try {
            String filename = ReportGenerator.generateProjectsReport();
            JOptionPane.showMessageDialog(this,
                "Report generated successfully!\nSaved as: " + filename,
                "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error generating report: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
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

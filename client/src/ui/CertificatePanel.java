package ui;

import model.Certificate;
import network.NetworkClient;
import network.Request;
import network.Response;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CertificatePanel extends JPanel {
    private final NetworkClient networkClient;
    private JTextField studentIdField;
    private JTextField studentNameField;
    private JTextField courseNameField;
    private JTextArea certificateArea;
    private JButton generateButton;
    private JButton printButton;
    private JButton saveButton;
    
    public CertificatePanel(NetworkClient networkClient) {
        this.networkClient = networkClient;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Input panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            "Certificate Details", 
            TitledBorder.LEADING, 
            TitledBorder.TOP
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Student ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Student ID:"), gbc);
        
        gbc.gridx = 1;
        studentIdField = new JTextField(20);
        inputPanel.add(studentIdField, gbc);
        
        // Student Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("Student Name:"), gbc);
        
        gbc.gridx = 1;
        studentNameField = new JTextField(20);
        inputPanel.add(studentNameField, gbc);
        
        // Course Name
        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(new JLabel("Course Name:"), gbc);
        
        gbc.gridx = 1;
        courseNameField = new JTextField(20);
        inputPanel.add(courseNameField, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        
        generateButton = new JButton("Generate Certificate");
        generateButton.addActionListener(this::handleGenerateCertificate);
        buttonPanel.add(generateButton);
        
        printButton = new JButton("Print");
        printButton.setEnabled(false);
        printButton.addActionListener(e -> printCertificate());
        buttonPanel.add(printButton);
        
        saveButton = new JButton("Save to File");
        saveButton.setEnabled(false);
        saveButton.addActionListener(e -> saveCertificateToFile());
        buttonPanel.add(saveButton);
        
        // Certificate preview
        certificateArea = new JTextArea(15, 50);
        certificateArea.setEditable(false);
        certificateArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        certificateArea.setBorder(BorderFactory.createTitledBorder("Certificate Preview"));
        
        // Add components to main panel
        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(certificateArea), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void handleGenerateCertificate(ActionEvent e) {
        try {
            // Validate inputs
            String studentId = studentIdField.getText().trim();
            String studentName = studentNameField.getText().trim();
            String courseName = courseNameField.getText().trim();
            
            if (studentId.isEmpty() || studentName.isEmpty() || courseName.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please fill in all fields", 
                    "Validation Error", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Create and send request
            Request request = new Request(Request.RequestType.GENERATE_CERTIFICATE);
            request.setData("studentId", Integer.parseInt(studentId));
            request.setData("studentName", studentName);
            request.setData("courseName", courseName);
            request.setData("issuerName", "Uganda University");
            
            Response response = networkClient.sendRequest(request);
            
            if (response.isSuccess()) {
                Certificate certificate = response.getData("certificate", Certificate.class);
                displayCertificate(certificate);
                printButton.setEnabled(true);
                saveButton.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to generate certificate: " + response.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Student ID must be a number", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
        } catch (IOException | ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, 
                "Error communicating with server: " + ex.getMessage(),
                "Network Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void displayCertificate(Certificate certificate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy");
        String formattedDate = dateFormat.format(certificate.getIssueDate());
        
        String certificateText = String.format(
            """
            __________________________________________________________________
            |                                                                 |
            |                    UGANDA UNIVERSITY                            |
            |                  CERTIFICATE OF ACHIEVEMENT                    |
            |                                                                 |
            |  This is to certify that                                        |
            |                                                                 |
            |  %-60s\n            |                                                                 |
            |  has successfully completed the course                          |
            |                                                                 |
            |  %-60s\n            |                                                                 |
            |  Date: %-50s\n            |  Certificate Number: %-40s\n            |                                                                 |
            |  %-60s\n            |  %-60s\n            |                                                                 |
            |_________________________________________________________________|
            """,
            centerText(certificate.getStudentName(), 60),
            centerText(certificate.getCourseName(), 60),
            formattedDate,
            certificate.getCertificateNumber(),
            "",
            centerText("Authorized Signature: ____________________", 60)
        );
        
        certificateArea.setText(certificateText);
    }
    
    private String centerText(String text, int width) {
        if (text.length() >= width) {
            return text;
        }
        
        int padding = (width - text.length()) / 2;
        return String.format("%" + (text.length() + padding) + "s", text);
    }
    
    private void printCertificate() {
        try {
            boolean complete = certificateArea.print();
            if (complete) {
                JOptionPane.showMessageDialog(this,
                    "Printing complete",
                    "Print",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                    "Printing cancelled",
                    "Print",
                    JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error printing certificate: " + ex.getMessage(),
                "Print Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void saveCertificateToFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Certificate");
        fileChooser.setSelectedFile(new File("certificate_" + 
            new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + 
            ".txt"));
        
        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            try (PrintWriter out = new PrintWriter(fileToSave)) {
                out.println(certificateArea.getText());
                JOptionPane.showMessageDialog(this,
                    "Certificate saved successfully to: " + fileToSave.getAbsolutePath(),
                    "Save Successful",
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                    "Error saving certificate: " + ex.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

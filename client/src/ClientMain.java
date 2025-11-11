import network.NetworkClient;
import ui.CertificatePanel;
import ui.LoginDialog;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class ClientMain extends JFrame {
    private final NetworkClient networkClient;
    private CertificatePanel certificatePanel;
    
    public ClientMain() {
        this.networkClient = new NetworkClient();
        initializeUI();
        showLoginDialog();
    }
    
    private void initializeUI() {
        setTitle("SIMS2 - Student Information Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
        
        // Create menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
        
        // Initialize certificate panel
        certificatePanel = new CertificatePanel(networkClient);
        add(certificatePanel);
    }
    
    private void showLoginDialog() {
        LoginDialog loginDialog = new LoginDialog(this, networkClient);
        loginDialog.setVisible(true);
        
        if (!loginDialog.isLoggedIn()) {
            System.exit(0);
        }
    }
    
    public static void main(String[] args) {
        try {
            // Set system look and feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Start the application
            SwingUtilities.invokeLater(() -> {
                ClientMain app = new ClientMain();
                app.setVisible(true);
            });
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                "Error starting application: " + e.getMessage(),
                "Startup Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}

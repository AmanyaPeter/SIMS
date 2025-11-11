package server;

import network.Request;
import network.Response;
import service.CertificateService;
import service.UserService;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServerMain {
    private static final int PORT = 12345;
    private static final int MAX_THREADS = 10;
    private static ServerSocket serverSocket;
    private static boolean isRunning = true;
    
    // Services
    private static final UserService userService = new UserService();
    private static final CertificateService certificateService = new CertificateService();
    
    public static void main(String[] args) {
        System.out.println("Starting SIMS2 Server...");
        ExecutorService threadPool = Executors.newFixedThreadPool(MAX_THREADS);
        
        try (ServerSocket server = new ServerSocket(PORT)) {
            serverSocket = server;
            System.out.println("Server started on port " + PORT);
            
            while (isRunning) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    System.out.println("New client connected: " + clientSocket.getInetAddress());
                    threadPool.execute(new ClientHandler(clientSocket));
                } catch (IOException e) {
                    if (isRunning) {
                        System.err.println("Error accepting client connection: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Could not start server: " + e.getMessage());
        } finally {
            threadPool.shutdown();
            System.out.println("Server stopped");
        }
    }
    
    private static class ClientHandler implements Runnable {
        private final Socket clientSocket;
        
        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }
        
        @Override
        public void run() {
            try (ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream());
                 ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream())) {
                
                while (!clientSocket.isClosed()) {
                    try {
                        // Read request from client
                        Request request = (Request) in.readObject();
                        System.out.println("Received request: " + request);
                        
                        // Process request
                        Response response = processRequest(request);
                        
                        // Send response back to client
                        out.writeObject(response);
                        out.flush();
                        
                    } catch (ClassNotFoundException e) {
                        System.err.println("Error reading request: " + e.getMessage());
                        break;
                    }
                }
                
            } catch (IOException e) {
                if (!clientSocket.isClosed()) {
                    System.err.println("Error handling client: " + e.getMessage());
                }
            } finally {
                try {
                    if (!clientSocket.isClosed()) {
                        clientSocket.close();
                    }
                } catch (IOException e) {
                    System.err.println("Error closing client socket: " + e.getMessage());
                }
            }
        }
        
        private Response processRequest(Request request) {
            try {
                switch (request.getType()) {
                    case LOGIN:
                        return handleLogin(request);
                    case GENERATE_CERTIFICATE:
                        return handleGenerateCertificate(request);
                    case GET_STUDENT_CERTIFICATES:
                        return handleGetStudentCertificates(request);
                    // Add more cases for other request types
                    default:
                        return new Response(Response.Status.ERROR, "Unsupported request type");
                }
            } catch (Exception e) {
                e.printStackTrace();
                return new Response(Response.Status.ERROR, "Server error: " + e.getMessage());
            }
        }
        
        private Response handleLogin(Request request) {
            String username = (String) request.getData("username");
            String password = (String) request.getData("password");
            
            // TODO: Implement actual authentication
            boolean authenticated = userService.authenticate(username, password);
            
            if (authenticated) {
                Response response = new Response(Response.Status.SUCCESS, "Login successful");
                response.setData("userRole", "STUDENT"); // or "ADMIN" based on user
                return response;
            } else {
                return new Response(Response.Status.UNAUTHORIZED, "Invalid credentials");
            }
        }
        
        private Response handleGenerateCertificate(Request request) {
            // TODO: Add authentication and authorization checks
            int studentId = (int) request.getData("studentId");
            String studentName = (String) request.getData("studentName");
            String courseName = (String) request.getData("courseName");
            String issuerName = (String) request.getData("issuerName");
            
            try {
                Certificate certificate = certificateService.generateCertificate(
                    studentId, studentName, courseName, issuerName);
                
                Response response = new Response(Response.Status.SUCCESS, "Certificate generated successfully");
                response.setData("certificate", certificate);
                return response;
            } catch (Exception e) {
                return new Response(Response.Status.ERROR, "Failed to generate certificate: " + e.getMessage());
            }
        }
        
        private Response handleGetStudentCertificates(Request request) {
            // TODO: Add authentication and authorization checks
            int studentId = (int) request.getData("studentId");
            
            try {
                List<Certificate> certificates = certificateService.getStudentCertificates(studentId);
                Response response = new Response(Response.Status.SUCCESS);
                response.setData("certificates", certificates);
                return response;
            } catch (Exception e) {
                return new Response(Response.Status.ERROR, "Failed to retrieve certificates: " + e.getMessage());
            }
        }
    }
    
    public static void stopServer() {
        isRunning = false;
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            System.err.println("Error closing server socket: " + e.getMessage());
        }
    }
}

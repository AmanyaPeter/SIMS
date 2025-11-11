package server;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private ObjectInputStream input;
    private ObjectOutputStream output;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try {
            // Set up input and output streams
            output = new ObjectOutputStream(clientSocket.getOutputStream());
            input = new ObjectInputStream(clientSocket.getInputStream());
            
            // Main request handling loop
            while (!clientSocket.isClosed()) {
                try {
                    // Read request from client
                    Object request = input.readObject();
                    
                    // Process request and prepare response
                    Object response = processRequest(request);
                    
                    // Send response back to client
                    if (response != null) {
                        output.writeObject(response);
                        output.flush();
                    }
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
            closeResources();
        }
    }

    private Object processRequest(Object request) {
        // TODO: Implement request processing logic
        // This is where you would handle different types of requests
        // For now, just echo the request back
        return request;
    }

    private void closeResources() {
        try {
            if (input != null) input.close();
            if (output != null) output.close();
            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
            }
        } catch (IOException e) {
            System.err.println("Error closing resources: " + e.getMessage());
        }
    }
}

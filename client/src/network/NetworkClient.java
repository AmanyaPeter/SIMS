package network;

import java.io.*;
import java.net.Socket;

public class NetworkClient {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 12345;
    
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    
    public void connect() throws IOException {
        socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
    }
    
    public Response sendRequest(Request request) throws IOException, ClassNotFoundException {
        if (socket == null || socket.isClosed()) {
            connect();
        }
        
        out.writeObject(request);
        out.flush();
        
        return (Response) in.readObject();
    }
    
    public void disconnect() {
        try {
            if (out != null) out.close();
            if (in != null) in.close();
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            System.err.println("Error disconnecting: " + e.getMessage());
        }
    }
    
    public boolean isConnected() {
        return socket != null && !socket.isClosed() && socket.isConnected();
    }
}

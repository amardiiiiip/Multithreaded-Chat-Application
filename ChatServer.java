import java.net.*;
import java.io.*;
import java.util.*;

public class ChatServer {

    // Store all connected clients
    static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(1234);
            System.out.println("Server started on port 1234...");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("New client connected");

                // Create client handler
                ClientHandler client = new ClientHandler(socket);
                clients.add(client);

                // Run client in new thread
                Thread t = new Thread(client);
                t.start();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
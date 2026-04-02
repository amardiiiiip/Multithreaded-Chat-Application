import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private String clientName;

    public ClientHandler(Socket socket) {
        this.socket = socket;

        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            // Ask client name
            out.println("Enter your name:");
            clientName = in.readLine();

            broadcast(clientName + " joined the chat");

        } catch (IOException e) {
            System.out.println("Error initializing client");
        }
    }

    @Override
    public void run() {
        String message;

        try {
            while ((message = in.readLine()) != null) {

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

                broadcast(clientName + ": " + message);
            }
        } catch (IOException e) {
            System.out.println("Client disconnected");
        } finally {
            try {
                socket.close();
                ChatServer.clients.remove(this);
                broadcast(clientName + " left the chat");
            } catch (IOException e) {}
        }
    }

    // Send message to all clients
    private void broadcast(String message) {
        for (ClientHandler client : ChatServer.clients) {
            client.out.println(message);
        }
    }
}
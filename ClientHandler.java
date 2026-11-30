import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private final ChatServer server;
    private PrintWriter writer;
    private String username;

    public ClientHandler(Socket clientSocket, ChatServer server) {
        this.clientSocket = clientSocket;
        this.server = server;
    }

    @Override
    public void run() {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(
                new OutputStreamWriter(clientSocket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            this.writer = out;

            writer.println("Enter username: ");
            this.username = reader.readLine();

            if (this.username == null || this.username.isBlank()) {
                return;
            }

            server.registerClient(this);
            System.out.println(username + " connected.");

            String message;
            while ((message = reader.readLine()) != null) {
                if ("/exit".equals(message)) {
                    break;
                }
                server.broadcast(username + ": " + message, this);
            }
        } catch (IOException e) {
        } finally {
            server.removeClient(this);
            if (username != null) {
                System.out.println(username + " disconnected.");
            }
            try {
                clientSocket.close();
            } catch (IOException e) {
            }
        }
    }

    public void sendMessage(String message) {
        if (writer != null) {
            writer.println(message);
        }
    }
}

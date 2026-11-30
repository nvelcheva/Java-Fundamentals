import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class MathClient {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {
        // try-with-resources автоматично затваря потоците, скенера и сокета при изход
        try (
            Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter out = new PrintWriter(
                new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
            Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
        ) {
            // Прочитане и извеждане на приветствения ред със списъка от команди
            String welcomeMessage = in.readLine();
            if (welcomeMessage != null) {
                System.out.println("Сървър: " + welcomeMessage);
            }

            while (true) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }

                String userInput = scanner.nextLine();
                out.println(userInput);

                // Прочитане на отговора от сървъра (точно един ред)
                String serverResponse = in.readLine();
                if (serverResponse == null) {
                    System.out.println("Сървърът затвори връзката.");
                    break;
                }

                System.out.println("Сървър: " + serverResponse);

                // Проверка дали потребителят е подал команда за изход
                String cmd = userInput.trim().toUpperCase();
                if (cmd.equals("EXIT") || cmd.equals("EX") || cmd.equals("ИЗХОД")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Грешка при свързване със сървъра: " + e.getMessage());
        }
        System.out.println("Клиентът приключи работа.");
    }
}
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MathServer {
    private static final int PORT = 5000;

    public static void main(String[] args) {
        ExecutorService pool = Executors.newCachedThreadPool();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Сървърът е стартиран и слуша на порт " + PORT + "...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Нов клиент се свърза: " + clientSocket.getRemoteSocketAddress());
                pool.execute(new ClientHandler(clientSocket));
            }
        } catch (IOException e) {
            System.err.println("Критична грешка в сървъра: " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }

    private static class ClientHandler implements Runnable {
        private final Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                PrintWriter out = new PrintWriter(
                    new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)
            ) {
                // 1. При свързване изпращаме на един ред списъка с допустимите команди
                out.println("Допустими команди: ADD <a b> | SUB <a b> | PARITY <a> | EXIT / ИЗХОД");

                String inputLine;
                // 2. Очакваме редове в активна сесия
                while ((inputLine = in.readLine()) != null) {
                    String trimmed = inputLine.trim();

                    if (trimmed.isEmpty()) {
                        out.println("ГРЕШКА: Празна команда.");
                        continue;
                    }

                    String[] parts = trimmed.split("\\s+");
                    String command = parts[0].toUpperCase();

                    // Проверка за изход (включително "EX", "EXIT", "ИЗХОД")
                    if (command.equals("EXIT") || command.equals("EX") || command.equals("ИЗХОД")) {
                        out.println("Довиждане! Връзката се затваря.");
                        break;
                    }

                    // Обработка на математическите операции (връща точно един ред)
                    String response = processCommand(command, parts);
                    out.println(response);
                }
            } catch (IOException e) {
                System.err.println("Грешка при комуникация с клиент: " + e.getMessage());
            } finally {
                try {
                    socket.close();
                    System.out.println("Връзката с клиента е затворена.");
                } catch (IOException e) {
                    System.err.println("Грешка при затваряне на сокета: " + e.getMessage());
                }
            }
        }

        private String processCommand(String command, String[] parts) {
            try {
                switch (command) {
                    case "ADD":
                    case "СЪБИРАНЕ":
                        if (parts.length != 3) {
                            return "ГРЕШКА: Командата " + command + " изисква точно 2 цели числа (напр. ADD 5 3).";
                        }
                        int addA = Integer.parseInt(parts[1]);
                        int addB = Integer.parseInt(parts[2]);
                        return "РЕЗУЛТАТ: " + (addA + addB);

                    case "SUB":
                    case "ИЗВАЖДАНЕ":
                        if (parts.length != 3) {
                            return "ГРЕШКА: Командата " + command + " изисква точно 2 цели числа (напр. SUB 10 4).";
                        }
                        int subA = Integer.parseInt(parts[1]);
                        int subB = Integer.parseInt(parts[2]);
                        return "РЕЗУЛТАТ: " + (subA - subB);

                    case "PARITY":
                    case "ЧЕТНОСТ":
                        if (parts.length != 2) {
                            return "ГРЕШКА: Командата " + command + " изисква точно 1 цяло число (напр. PARITY 7).";
                        }
                        int num = Integer.parseInt(parts[1]);
                        return (num % 2 == 0) ? "ЧЕТНО" : "НЕЧЕТНО";

                    default:
                        return "ГРЕШКА: Непозната команда '" + command + "'.";
                }
            } catch (NumberFormatException e) {
                return "ГРЕШКА: Аргументите трябва да бъдат валидни цели числа.";
            }
        }
    }
}
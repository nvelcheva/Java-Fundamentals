import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 1234;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started on port " + port);

            while (true) {
                Socket client = serverSocket.accept();
                System.out.println("Client connected!");

                try (
                    BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                    PrintWriter out = new PrintWriter(client.getOutputStream(), true)
                ) {
                    
                    out.println("Komandi: ADD a b, SUB a b, EVEN a, EXIT / IZKHOD");

                    String line;
                    while ((line = in.readLine()) != null) {
                        String[] parts = line.trim().split("\\s+");
                        String cmd = parts[0].toUpperCase();

                        if (cmd.equals("EXIT") || cmd.equals("EX") || cmd.equals("ИЗХОД")) {
                            out.println("Chao! Vryzkata se zatvarq.");
                            break;
                        }

                        if (cmd.equals("ADD")) {
                            if (parts.length != 3) {
                                out.println("Greshka: ADD iska 2 chisla!");
                                continue;
                            }
                            try {
                                int a = Integer.parseInt(parts[1]);
                                int b = Integer.parseInt(parts[2]);
                                out.println("Rezultat: " + (a + b));
                            } catch (NumberFormatException e) {
                                out.println("Greshka: Nevalidni chisla!");
                            }
                        } else if (cmd.equals("SUB")) {
                            if (parts.length != 3) {
                                out.println("Greshka: SUB iska 2 chisla!");
                                continue;
                            }
                            try {
                                int a = Integer.parseInt(parts[1]);
                                int b = Integer.parseInt(parts[2]);
                                out.println("Rezultat: " + (a - b));
                            } catch (NumberFormatException e) {
                                out.println("Greshka: Nevalidni chisla!");
                            }
                        } else if (cmd.equals("EVEN")) {
                            if (parts.length != 2) {
                                out.println("Greshka: EVEN iska 1 chislo!");
                                continue;
                            }
                            try {
                                int a = Integer.parseInt(parts[1]);
                                if (a % 2 == 0) {
                                    out.println("ЧЕТНО");
                                } else {
                                    out.println("НЕЧЕТНО");
                                }
                            } catch (NumberFormatException e) {
                                out.println("Greshka: Nevalidno chislo!");
                            }
                        } else {
                            out.println("Greshka: Nepoznata komanda!");
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Greshka s klienta: " + e.getMessage());
                } finally {
                    client.close();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
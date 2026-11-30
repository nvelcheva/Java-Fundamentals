import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = "127.0.0.1";
        int port = 1234;

        try (
            Socket socket = new Socket(host, port);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner sc = new Scanner(System.in)
        ) {
    
            String serverMsg = in.readLine();
            System.out.println("Server: " + serverMsg);

            while (true) {
                System.out.print("Vuvedi komanda: ");
                String input = sc.nextLine();
                out.println(input);

                String response = in.readLine();
                if (response == null) {
                    break;
                }
                System.out.println("Server: " + response);

                String check = input.trim().toUpperCase();
                if (check.equals("EXIT") || check.equals("EX") || check.equals("ИЗХОД")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Ne moje da se svurje sus survura: " + e.getMessage());
        }
    }
}
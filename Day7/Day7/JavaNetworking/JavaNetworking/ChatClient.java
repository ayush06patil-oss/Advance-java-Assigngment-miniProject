import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 8722;

        try (Socket socket = new Socket(host, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to Chat Server (" + host + ":" + port + "). Type 'quit' to exit.");
            while (true) {
                System.out.print("You (Client): ");
                String msg = scanner.nextLine();
                out.println(msg);

                String response = in.readLine();
                if (response == null || "quit".equalsIgnoreCase(msg.trim())) {
                    break;
                }
                System.out.println("Server: " + response);
            }
        } catch (IOException e) {
            System.out.println("Chat Client Error (Start ChatServer first!): " + e.getMessage());
        }
    }
}

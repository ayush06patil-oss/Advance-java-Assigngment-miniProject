import java.net.*;
import java.io.*;

public class Client {

    static final String SERVER_IP = "172.10.9.135";
    static final int PORT = 8722;

    public static void main(String[] args) {

        try {

            Socket socket = new Socket(SERVER_IP, PORT);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

            System.out.println("Connected to server!");

            System.out.print(in.readLine() + " ");

            String username = keyboard.readLine();
            out.println(username);

            System.out.println("Chat started!");
            System.out.println("Type quit to exit.");

            Thread receiver = new Thread(() -> {

                try {

                    String msg;

                    while ((msg = in.readLine()) != null) {
                        System.out.println("\n" + msg);
                        System.out.print(username + ": ");
                    }

                } catch (Exception e) {
                    System.out.println("Connection closed.");
                }
            });

            receiver.setDaemon(true);
            receiver.start();

            String message;

            while ((message = keyboard.readLine()) != null) {

                out.println(message);

                if (message.equalsIgnoreCase("quit")) {
                    break;
                }

                System.out.print(username + ": ");
            }

            socket.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
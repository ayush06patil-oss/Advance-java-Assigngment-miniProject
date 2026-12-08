import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("192.168.56.1", 5000);

            System.out.println("Connected to server!");
            System.out.println("Type messages below:");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

            BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in));

            Thread receive = new Thread(() -> {
                try {
                    String msg;

                    while ((msg = in.readLine()) != null) {
                        System.out.println("\nServer: " + msg);

                        if (msg.equalsIgnoreCase("exit")) {
                            System.out.println("Server disconnected.");
                            System.exit(0);
                        }

                        System.out.print("Client: ");
                    }
                } catch (Exception e) {
                    System.out.println("Connection closed.");
                }
            });

            receive.start();

            String message;

            while ((message = keyboard.readLine()) != null) {
                out.println(message);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

import java.io.*;
import java.net.*;
import java.util.*;

public class Server2 {

    static ArrayList<ClientHandler> clients = new ArrayList<>();

    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(5000);

            System.out.println("Chat Server Started...");
            System.out.println("Waiting for clients...");

            while (true) {

                Socket socket = server.accept();

                ClientHandler client =
                    new ClientHandler(socket);

                clients.add(client);

                client.start();
            }

        } catch (IOException e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }

    static void broadcast(String message, ClientHandler sender) {

        synchronized (clients) {
            for (ClientHandler client : clients) {
                if (client != sender) {
                    client.out.println(message);
                }
            }
        }
    }

    static void removeClient(ClientHandler client) {
        synchronized (clients) {
            clients.remove(client);
        }
    }

    static class ClientHandler extends Thread {

        Socket socket;
        BufferedReader in;
        PrintWriter out;
        String username;

        ClientHandler(Socket socket) {
            this.socket = socket;

            try {
                in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

                out = new PrintWriter(
                    socket.getOutputStream(), true);

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        public void run() {

            try {
                username = in.readLine();

                System.out.println(username + " connected.");

                broadcast(username + " joined the chat!", this);

                String message;

                while ((message = in.readLine()) != null) {

                    System.out.println(username + ": " + message);

                    broadcast(username + ": " + message, this);
                }

            } catch (IOException e) {
                System.out.println(username + " disconnected.");
            } finally {

                removeClient(this);

                if (username != null) {
                    broadcast(username + " left the chat!", this);
                }

                try {
                    socket.close();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}

package network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class GameServer {

    public static final int PORT = 5000;
    private static final String HISTORY_FILENAME = "pokemon_matches_history.txt";

    public void startServer() {
        Path file = Path.of(HISTORY_FILENAME);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started and waiting for client");

            while (true) {
                try (Socket client = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                     PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {

                    System.out.println("Client connected");

                    String message = in.readLine();

                    if(message != null) {
                        Files.writeString(file, message + System.lineSeparator(),
                                StandardOpenOption.CREATE, StandardOpenOption.APPEND);

                        out.println("OK");
                    }

                } catch (IOException e) {
                    System.out.println("Client error: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        GameServer server = new GameServer();
        server.startServer();
    }
}
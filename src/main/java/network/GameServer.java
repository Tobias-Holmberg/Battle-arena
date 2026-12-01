package network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class GameServer {

    public static final int PORT = 5000;
    public static final String HISTORY_FILENAME = "pokemon_matches_history.txt";
    private static final String HISTORY_HEADER =
            "     Player     |       Player's Pokémon        |      Opponent's Pokémon       | Result | Rounds " +
            "\n--------------------------------------------------------------------------------------------------";
    private final Path historyFile = Path.of(HISTORY_FILENAME);

    public void startServer() {
        //Initialize history file
        if (!initializeHistoryFile()) {
            return;
        }

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started and waiting for client");

            while (true) {
                try (Socket client = serverSocket.accept();
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8));
                     PrintWriter out = new PrintWriter(
                             new OutputStreamWriter(client.getOutputStream(), StandardCharsets.UTF_8),true)) {

                    System.out.println("Client connected");

                    String message = in.readLine();

                    if(message != null) {
                        Files.writeString(historyFile, message + System.lineSeparator(),
                                StandardCharsets.UTF_8, StandardOpenOption.APPEND);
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

    private boolean initializeHistoryFile() {
        try {
            if (Files.notExists(historyFile)) {
                Files.writeString(historyFile, HISTORY_HEADER + System.lineSeparator(),
                        StandardCharsets.UTF_8, StandardOpenOption.CREATE);
                System.out.println("History file created.");
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error initializing history file: " + e.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {
        GameServer server = new GameServer();
        server.startServer();
    }
}
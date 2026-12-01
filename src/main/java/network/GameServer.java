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
    public static final String HISTORY_FILENAME = "pokemon_matches_history.txt";
    private static final String HISTORY_HEADER =
            "     Player     |       Player's Pokémon        |      Opponent's Pokémon       | Result | Rounds " +
            "\n--------------------------------------------------------------------------------------------------";
    private final Path historyFile = Path.of(HISTORY_FILENAME);

    public static boolean hasMatchResults() {
        try (BufferedReader in = Files.newBufferedReader(Path.of(HISTORY_FILENAME))) {
            // skip two header lines
            in.readLine();
            in.readLine();
            return in.readLine() != null;
        } catch (IOException e) {
            System.out.println("Error while checking history file: " + e.getMessage());
            return false;
        }
    }

    public void startServer() {
        //Initialize history file
        if (!initializeHistoryFile()) {
            return;
        }

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started and waiting for client");

            while (true) {
                try (Socket client = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                     PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {

                    System.out.println("Client connected");

                    String message = in.readLine();

                    if(message != null) {
                        Files.writeString(historyFile, message + System.lineSeparator(),
                                StandardOpenOption.APPEND);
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
                        StandardOpenOption.CREATE);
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
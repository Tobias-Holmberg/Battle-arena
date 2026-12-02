package network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class GameClient {

    private static final String HOST = "localhost";
    private static final int PORT = GameServer.PORT;

    public void startClient(String playerName, String result) {
        if (playerName == null || playerName.isBlank()
                || result == null || result.isBlank()) {
            System.out.println("Invalid player name or result");
            return;
        }

        try (Socket socket = new Socket(HOST, PORT);
             PrintWriter out = new PrintWriter(
                    new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {

            System.out.println("Connected to the server");

            out.format("%15s |%s%n", playerName, result);

            String response = in.readLine();

            if ("OK".equals(response)) {
                System.out.println("Result successfully saved");
            } else {
                System.out.println("Failed to save result");
            }

        } catch (IOException e) {
            System.out.println("Client failed to connect: " + e.getMessage());
        }
    }
}

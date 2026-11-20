package network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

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
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Connected to the server");

            out.println("playerName = " + playerName + "; result = " + result);

            String response = in.readLine();

            if ("OK".equals(response)) {
                System.out.println("Result successfully saved");
            } else {
                System.out.println("Failed to save result");
            }

        } catch (IOException e) {
            System.out.println("Client failed to connect" + e.getMessage());
        }
    }
}

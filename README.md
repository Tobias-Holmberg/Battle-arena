# Battle Arena

A simple Java console game where a player chooses a Pokémon and battles an opponent.

## Requirements

- Java 22 or later
- IntelliJ IDEA (or another Java IDE)
- JUnit 5 to run the tests

## Run the game in IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Run `network.GameServer` to start the match-history server.
3. Run `Main` to start the console game.
4. Keep the server running while playing if you want match results saved.

The game connects to the history server on `localhost:5000`. If the server is not running, the match can still be played, but saving its result will fail.

## Run tests

In IntelliJ IDEA, right-click `src/test/java` and select **Run 'All Tests'**.

## Match history

Match results are saved in `pokemon_matches_history.txt` in the application's working directory. Run the game with the project root as the working directory to keep the file there.
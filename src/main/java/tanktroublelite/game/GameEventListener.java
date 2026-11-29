package tanktroublelite.game;

import tanktroublelite.maze.Maze;

import java.util.Optional;

/*
Created GameEventListener interface (Observer pattern). Classes that want to react to
things happening in the game, such as the scoreboard and the display, implement this interface
and register with the Game. Both methods have empty defaults so listeners only override what they need.
*/
public interface GameEventListener {
    /*
     Called when a new round begins, with the maze chosen for that round.
     Listeners can use it to reset messages or update their display.
     */
    default void onRoundStarted(Maze maze) {
    }

    /*
     Called when a round ends, with the winning player or an empty Optional for a draw.
     Listeners can use it to update scores or show a result message.
     */
    default void onRoundEnded(Optional<Player> winner) {
    }
}

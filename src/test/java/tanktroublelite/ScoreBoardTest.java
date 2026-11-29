package tanktroublelite;

import org.junit.jupiter.api.Test;
import tanktroublelite.game.Player;
import tanktroublelite.game.Scoreboard;
import tanktroublelite.maze.Direction;
import tanktroublelite.strategy.KeyboardMovementStrategy;

import java.awt.Color;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ScoreBoardTest {

    @Test
    void testWinnerGetsAPointAndDrawGetsNone() {
        Player a = new Player("A", Color.RED, new KeyboardMovementStrategy(), Direction.RIGHT);
        Player b = new Player("B", Color.BLUE, new KeyboardMovementStrategy(), Direction.LEFT);
        Scoreboard scoreboard = new Scoreboard(Arrays.asList(a, b));

        scoreboard.onRoundEnded(Optional.of(a));
        scoreboard.onRoundEnded(Optional.of(a));
        scoreboard.onRoundEnded(Optional.empty());

        assertEquals(2, scoreboard.getScore(a));
        assertEquals(0, scoreboard.getScore(b));
    }
}

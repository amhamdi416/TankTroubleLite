package tanktroublelite;

import org.junit.jupiter.api.Test;
import tanktroublelite.maze.Direction;
import tanktroublelite.strategy.KeyboardMovementStrategy;

import static org.junit.jupiter.api.Assertions.*;

class KeyboardMovementStrategyTest {

    @Test
    void testStartsIdle() {
        KeyboardMovementStrategy strategy = new KeyboardMovementStrategy();

        assertEquals(0, strategy.getXMove());
        assertEquals(0, strategy.getYMove());
    }

    @Test
    void testPressedDirectionIsReported() {
        KeyboardMovementStrategy strategy = new KeyboardMovementStrategy();
        strategy.press(Direction.RIGHT);

        assertEquals(1, strategy.getXMove());
        assertEquals(0, strategy.getYMove());
    }

    @Test
    void testReleaseStopsMovement() {
        KeyboardMovementStrategy strategy = new KeyboardMovementStrategy();
        strategy.press(Direction.UP);
        strategy.release(Direction.UP);

        assertEquals(0, strategy.getXMove());
        assertEquals(0, strategy.getYMove());
    }

    @Test
    void testMostRecentDirectionWinsAndFallsBack() {
        KeyboardMovementStrategy strategy = new KeyboardMovementStrategy();
        strategy.press(Direction.LEFT);
        strategy.press(Direction.DOWN);

        assertEquals(0, strategy.getXMove());
        assertEquals(1, strategy.getYMove());

        strategy.release(Direction.DOWN);

        assertEquals(-1, strategy.getXMove());
        assertEquals(0, strategy.getYMove());
    }
}

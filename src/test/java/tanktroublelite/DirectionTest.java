package tanktroublelite;

import org.junit.jupiter.api.Test;
import tanktroublelite.maze.Direction;

import static org.junit.jupiter.api.Assertions.*;

class DirectionTest {

    @Test
    void testOffsetsMatchDirection() {
        assertEquals(-1, Direction.UP.getDy());
        assertEquals(1, Direction.DOWN.getDy());
        assertEquals(-1, Direction.LEFT.getDx());
        assertEquals(1, Direction.RIGHT.getDx());
    }

    @Test
    void testEveryDirectionHasAnOpposite() {
        assertEquals(Direction.DOWN, Direction.UP.opposite());
        assertEquals(Direction.UP, Direction.DOWN.opposite());
        assertEquals(Direction.RIGHT, Direction.LEFT.opposite());
        assertEquals(Direction.LEFT, Direction.RIGHT.opposite());
    }

    @Test
    void testFromDeltaFindsDirection() {
        assertEquals(Direction.LEFT, Direction.fromDelta(-1, 0).orElseThrow(AssertionError::new));
    }

    @Test
    void testFromDeltaReturnsEmptyForNoMovement() {
        assertFalse(Direction.fromDelta(0, 0).isPresent());
    }
}

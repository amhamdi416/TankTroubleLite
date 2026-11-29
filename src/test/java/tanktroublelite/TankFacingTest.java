package tanktroublelite;

import org.junit.jupiter.api.Test;
import tanktroublelite.maze.Direction;
import tanktroublelite.maze.Maze;
import tanktroublelite.maze.MazeBuilder;
import tanktroublelite.strategy.BasicLeftMovementStrategy;
import tanktroublelite.strategy.BasicRightMovementStrategy;
import tanktroublelite.tank.Tank;

import static org.junit.jupiter.api.Assertions.*;

class TankFacingTest {

    @Test
    void testTankFacesRightByDefault() {
        Tank tank = new Tank(1, 1, new BasicRightMovementStrategy());

        assertEquals(Direction.RIGHT, tank.getFacing());
    }

    @Test
    void testTankTurnsToFaceItsMovement() {
        Maze maze = new MazeBuilder(10, 10).build();
        Tank tank = new Tank(5, 5, new BasicLeftMovementStrategy(), Direction.UP);

        tank.move(maze);

        assertEquals(Direction.LEFT, tank.getFacing());
        assertEquals(4, tank.getX());
    }

    @Test
    void testTankStillTurnsWhenBlockedByWall() {
        Maze maze = new MazeBuilder(10, 10).addWall(6, 5).build();
        Tank tank = new Tank(5, 5, new BasicRightMovementStrategy(), Direction.UP);

        tank.move(maze);

        assertEquals(Direction.RIGHT, tank.getFacing());
        assertEquals(5, tank.getX());
    }
}

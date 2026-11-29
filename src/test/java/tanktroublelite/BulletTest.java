package tanktroublelite;

import org.junit.jupiter.api.Test;
import tanktroublelite.game.Bullet;
import tanktroublelite.maze.Direction;
import tanktroublelite.maze.Maze;
import tanktroublelite.maze.MazeBuilder;

import static org.junit.jupiter.api.Assertions.*;

class BulletTest {

    @Test
    void testBulletTravelsOneCellPerAdvance() {
        Maze maze = new MazeBuilder(10, 10).build();
        Bullet bullet = new Bullet(2, 2, Direction.RIGHT, 10, null);

        bullet.advance(maze);

        assertEquals(3, bullet.getX());
        assertEquals(2, bullet.getY());
    }

    @Test
    void testBulletBouncesOffWall() {
        Maze maze = new MazeBuilder(10, 10).addWall(4, 2).build();
        Bullet bullet = new Bullet(3, 2, Direction.RIGHT, 10, null);

        bullet.advance(maze);

        assertEquals(3, bullet.getX());
        assertEquals(Direction.LEFT, bullet.getDirection());

        bullet.advance(maze);

        assertEquals(2, bullet.getX());
    }

    @Test
    void testBulletBouncesOffMazeEdge() {
        Maze maze = new MazeBuilder(10, 10).build();
        Bullet bullet = new Bullet(9, 4, Direction.RIGHT, 10, null);

        bullet.advance(maze);

        assertEquals(Direction.LEFT, bullet.getDirection());
    }

    @Test
    void testBulletExpiresAfterItsLifetime() {
        Maze maze = new MazeBuilder(10, 10).build();
        Bullet bullet = new Bullet(0, 0, Direction.RIGHT, 2, null);

        assertFalse(bullet.isExpired());
        bullet.advance(maze);
        assertFalse(bullet.isExpired());
        bullet.advance(maze);
        assertTrue(bullet.isExpired());
    }
}

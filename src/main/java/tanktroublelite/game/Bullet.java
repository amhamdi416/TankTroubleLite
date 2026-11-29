package tanktroublelite.game;

import tanktroublelite.maze.Direction;
import tanktroublelite.maze.Maze;

/*
   Created Bullet class which travels one cell per tick in a straight line, bounces off walls and
   maze edges by reversing direction, and disappears after a limited number of ticks.

*/
public class Bullet {
    private int x;
    private int y;
    private Direction direction;
    private int ticksLeft;
    private final Player owner;

    /*
     Creates a bullet at (x, y) traveling in the given direction for a limited number of ticks.
     The owner is remembered so the game can limit how many bullets each player has in flight.
     */
    public Bullet(int x, int y, Direction direction, int ticksToLive, Player owner) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.ticksLeft = ticksToLive;
        this.owner = owner;
    }

    /*
     Returns the bullet's current column.
     Used for hit detection and drawing.
     */
    public int getX() {
        return x;
    }

    /*
     Returns the bullet's current row.
     Used for hit detection and drawing.
     */
    public int getY() {
        return y;
    }

    /*
     Returns the direction the bullet is currently travelling.
     Changes each time the bullet bounces.
     */
    public Direction getDirection() {
        return direction;
    }

    /*
     Returns the player who fired this bullet.
     Used to enforce the per-player bullet limit.
     */
    public Player getOwner() {
        return owner;
    }

    /*
     Returns true once the bullet has used up all of its ticks.
     Expired bullets are removed from the game.
     */
    public boolean isExpired() {
        return ticksLeft <= 0;
    }

    /*
     Uses up one tick and moves one cell forward, or reverses direction if the next cell is a wall or off the grid.
     This is how bullets bounce around the maze.
     */
    public void advance(Maze maze) {
        ticksLeft--;
        int nextX = x + direction.getDx();
        int nextY = y + direction.getDy();

        if (maze.canMoveTo(nextX, nextY)) {
            x = nextX;
            y = nextY;
        } else {
            direction = direction.opposite();
        }
    }
}

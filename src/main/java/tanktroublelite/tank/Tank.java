package tanktroublelite.tank;

import tanktroublelite.maze.Direction;
import tanktroublelite.maze.Maze;
import tanktroublelite.strategy.MovementStrategy;

/*
Created Tank class which stores the tank's position and facing direction and uses
a movement strategy to move while avoiding walls and maze boundaries
*/
public class Tank {
    private int x;
    private int y;
    private Direction facing;
    private final MovementStrategy movementStrategy;

    /*
     Creates a tank at the starting cell (x, y) that moves according to the given strategy and faces right.
     Passing in the strategy lets different tanks behave differently without changing this class.
     */
    public Tank(int x, int y, MovementStrategy movementStrategy) {
        this(x, y, movementStrategy, Direction.RIGHT);
    }

    /*
     Creates a tank at (x, y) with the given strategy and starting facing direction.
     The facing direction decides where the tank's bullets will travel.
     */
    public Tank(int x, int y, MovementStrategy movementStrategy, Direction facing) {
        this.x = x;
        this.y = y;
        this.movementStrategy = movementStrategy;
        this.facing = facing;
    }

    /*
     Returns the tank's current column in the maze.
     Used by other classes, such as the game display, to know where the tank is.
     */
    public int getX() {
        return x;
    }

    /*
     Returns the tank's current row in the maze.
     Used by other classes, such as the game display, to know where the tank is.
     */
    public int getY() {
        return y;
    }

    /*
     Returns the direction the tank is currently facing.
     Used to draw the tank's barrel and to decide which way a fired bullet travels.
     */
    public Direction getFacing() {
        return facing;
    }

    /*
     Turns the tank toward the direction its strategy asks for, then moves one step that way, but only if the
     destination cell is inside the maze and not a wall; otherwise the tank stays put (but still turns).
     This is how tanks are kept from driving through walls or off the grid.
     */
    public void move(Maze maze) {
        int xMove = movementStrategy.getXMove();
        int yMove = movementStrategy.getYMove();
        Direction.fromDelta(xMove, yMove).ifPresent(direction -> facing = direction);

        int newX = x + xMove;
        int newY = y + yMove;

        if (maze.canMoveTo(newX, newY)) {
            x = newX;
            y = newY;
        }
    }
}
package tanktroublelite.maze;

import java.util.Optional;

/*
Created Direction enum which represents the four ways a tank or bullet can
travel on the grid. Each direction carries its own x/y offset, so other classes
never need if/else or switch statements to work out where a direction leads.
*/
public enum Direction {
    UP(0, -1),
    DOWN(0, 1),
    LEFT(-1, 0),
    RIGHT(1, 0);

    private final int dx;
    private final int dy;

    /*
     Creates a direction with the given horizontal and vertical offsets.
     Only used by the enum constants above.
     */
    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /*
     Returns how many columns this direction moves (-1, 0, or 1).
     Used to compute the next cell for tanks and bullets.
     */
    public int getDx() {
        return dx;
    }

    /*
     Returns how many rows this direction moves (-1, 0, or 1).
     Used to compute the next cell for tanks and bullets.
     */
    public int getDy() {
        return dy;
    }

    /*
     Returns the direction pointing the opposite way.
     Used when a bullet bounces off a wall, since a straight-line bounce on the grid reverses it.
     */
    public Direction opposite() {
        for (Direction candidate : values()) {
            if (candidate.dx == -dx && candidate.dy == -dy) {
                return candidate;
            }
        }
        throw new IllegalStateException("No opposite direction for " + this);
    }

    /*
     Finds the direction matching the given offsets, or an empty Optional if none matches (for example 0, 0).
     Lets a tank turn to face whichever way its movement strategy asks it to move.
     */
    public static Optional<Direction> fromDelta(int dx, int dy) {
        for (Direction candidate : values()) {
            if (candidate.dx == dx && candidate.dy == dy) {
                return Optional.of(candidate);
            }
        }
        return Optional.empty();
    }
}

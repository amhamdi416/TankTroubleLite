package tanktroublelite.strategy;

import tanktroublelite.maze.Direction;

import java.util.ArrayDeque;
import java.util.Deque;

/*
Created KeyboardMovementStrategy class (Strategy pattern) which lets a human player steer a tank.
It remembers which direction keys are currently held, and the tank asks it for its movement each step.
*/
public class KeyboardMovementStrategy implements MovementStrategy, DirectionalInput {
    private final Deque<Direction> held = new ArrayDeque<>();

    /*
     Records that a direction is being held and makes it the active one.
     If the direction was already held it is simply moved to the front.
     */
    @Override
    public void press(Direction direction) {
        held.remove(direction);
        held.addFirst(direction);
    }

    /*
     Forgets a held direction, so the tank stops or falls back to the next most recent held direction.
     Releasing a direction that was not held does nothing.
     */
    @Override
    public void release(Direction direction) {
        held.remove(direction);
    }

    /*
     Returns the horizontal movement of the active direction, or 0 if no key is held.
     Called by the tank each time it tries to move.
     */
    @Override
    public int getXMove() {
        return held.isEmpty() ? 0 : held.peekFirst().getDx();
    }

    /*
     Returns the vertical movement of the active direction, or 0 if no key is held.
     Called by the tank each time it tries to move.
     */
    @Override
    public int getYMove() {
        return held.isEmpty() ? 0 : held.peekFirst().getDy();
    }
}

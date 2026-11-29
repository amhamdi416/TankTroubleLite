package tanktroublelite.input;

import tanktroublelite.maze.Direction;
import tanktroublelite.strategy.DirectionalInput;

/* Created StopMoveCommand class (Command pattern) which tells a tank's input that a direction key was let go. */
public class StopMoveCommand implements Command {
    private final DirectionalInput input;
    private final Direction direction;

    /*
     Creates a command that releases the given direction on the given input.
     The input and direction are injected so one class works for every key.
     */
    public StopMoveCommand(DirectionalInput input, Direction direction) {
        this.input = input;
        this.direction = direction;
    }

    /**
     * Releases the direction so the tank stops moving that way.
     * Run when the matching key goes up.
     */
    @Override
    public void execute() {
        input.release(direction);
    }
}

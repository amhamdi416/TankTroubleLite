package tanktroublelite.input;

import tanktroublelite.maze.Direction;
import tanktroublelite.strategy.DirectionalInput;

/* Created StartMoveCommand class (Command pattern) which tells a tank's input that a direction key is now held down. */
public class StartMoveCommand implements Command {
    private final DirectionalInput input;
    private final Direction direction;

    /*
     Creates a command that presses the given direction on the given input.
     The input and direction are injected so one class works for every key.
     */
    public StartMoveCommand(DirectionalInput input, Direction direction) {
        this.input = input;
        this.direction = direction;
    }

    /*
     Presses the direction so the tank starts moving that way.
     Run when the matching key goes down.
     */
    @Override
    public void execute() {
        input.press(direction);
    }
}

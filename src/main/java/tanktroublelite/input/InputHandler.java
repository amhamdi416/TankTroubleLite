package tanktroublelite.input;

import tanktroublelite.game.Player;
import tanktroublelite.maze.Direction;
import tanktroublelite.strategy.DirectionalInput;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
Created InputHandler class which listens to the keyboard and looks up the Command bound to each key.
Because keys map to commands, there are no if/else or switch statements for key handling,
and keys can be rebound by changing the bindings instead of the code.
*/
public class InputHandler extends KeyAdapter {
    private static final Command DO_NOTHING = () -> {
    };

    private final Map<Integer, Command> pressCommands = new HashMap<>();
    private final Map<Integer, Command> releaseCommands = new HashMap<>();
    private final Set<Integer> heldKeys = new HashSet<>();

    /*
     Binds a key to one command for when it goes down and another for when it comes back up.
     Returns this handler so bindings can be chained.
     */
    public InputHandler bind(int keyCode, Command onPress, Command onRelease) {
        pressCommands.put(keyCode, onPress);
        releaseCommands.put(keyCode, onRelease);
        return this;
    }

    /*
     Binds a key to a command that runs only when the key goes down.
     Used for one-shot actions such as firing.
     */
    public InputHandler bind(int keyCode, Command onPress) {
        return bind(keyCode, onPress, DO_NOTHING);
    }

    /*
     Binds one key per direction so holding a key steers the given input that way.
     Pressing starts the movement and releasing stops it.
     */
    public InputHandler bindMovement(DirectionalInput input, Map<Direction, Integer> keysByDirection) {
        keysByDirection.forEach((direction, keyCode) ->
                bind(keyCode, new StartMoveCommand(input, direction), new StopMoveCommand(input, direction)));
        return this;
    }

    /*
     Binds a key that fires a bullet for the given player.
     Convenience wrapper around bind() and FireCommand.
     */
    public InputHandler bindFire(int keyCode, Player player) {
        return bind(keyCode, new FireCommand(player));
    }

    /*
     Runs the press command for the key, ignoring the operating system's repeated key-down events.
     This keeps one key press to exactly one shot.
     */
    @Override
    public void keyPressed(KeyEvent event) {
        int keyCode = event.getKeyCode();
        if (heldKeys.add(keyCode)) {
            pressCommands.getOrDefault(keyCode, DO_NOTHING).execute();
        }
    }

    /*
     Runs the release command for the key and marks it as no longer held.
     Lets held-down movement stop when the key is let go.
     */
    @Override
    public void keyReleased(KeyEvent event) {
        int keyCode = event.getKeyCode();
        heldKeys.remove(keyCode);
        releaseCommands.getOrDefault(keyCode, DO_NOTHING).execute();
    }
}

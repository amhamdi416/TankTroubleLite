package tanktroublelite;

import tanktroublelite.game.CornerSpawnPolicy;
import tanktroublelite.game.Game;
import tanktroublelite.game.GameSettings;
import tanktroublelite.game.Player;
import tanktroublelite.game.Scoreboard;
import tanktroublelite.input.InputHandler;
import tanktroublelite.maze.Direction;
import tanktroublelite.maze.Maze;
import tanktroublelite.maze.MazeFactory;
import tanktroublelite.maze.MazeProvider;
import tanktroublelite.maze.RandomMazeProvider;
import tanktroublelite.strategy.KeyboardMovementStrategy;
import tanktroublelite.ui.GamePanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Supplier;

/*
Created Main class which is the program's entry point and the only place that creates concrete
classes and wires them together (dependency injection). Everything else receives what it needs
through its constructor.
*/
public class Main {
    private static final int TICK_MILLIS = 50;

    /*
     Starts the game on the Swing event thread.
     Swing programs should build and update their windows on that thread.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::launch);
    }

    /*
     Builds the maze provider, players, game, input bindings, and window, then starts the game timer.
     This is the single place where all the pieces are connected.
     */
    private static void launch() {
        MazeFactory factory = new MazeFactory();
        List<Supplier<Maze>> layouts = Arrays.asList(
                factory::createSmallMaze,
                factory::createOpenMaze,
                factory::createCorridorMaze);
        MazeProvider mazeProvider = new RandomMazeProvider(layouts, new Random());

        KeyboardMovementStrategy redControls = new KeyboardMovementStrategy();
        KeyboardMovementStrategy blueControls = new KeyboardMovementStrategy();
        Player red = new Player("Red", new Color(200, 50, 50), redControls, Direction.RIGHT);
        Player blue = new Player("Blue", new Color(50, 90, 200), blueControls, Direction.LEFT);
        List<Player> players = Arrays.asList(red, blue);

        Game game = new Game(mazeProvider, new CornerSpawnPolicy(), players, GameSettings.defaults());
        Scoreboard scoreboard = new Scoreboard(players);

        InputHandler input = new InputHandler()
                .bindMovement(redControls, keys(KeyEvent.VK_W, KeyEvent.VK_S, KeyEvent.VK_A, KeyEvent.VK_D))
                .bindFire(KeyEvent.VK_Q, red)
                .bindMovement(blueControls, keys(KeyEvent.VK_UP, KeyEvent.VK_DOWN, KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT))
                .bindFire(KeyEvent.VK_SPACE, blue);

        GamePanel panel = new GamePanel(game, scoreboard, input,
                "Red: W A S D to move, Q to fire     Blue: arrow keys to move, Space to fire");
        game.addListener(scoreboard);
        game.addListener(panel);
        game.startRound();

        JFrame frame = new JFrame("Tank Trouble Lite");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        panel.requestFocusInWindow();

        new Timer(TICK_MILLIS, event -> {
            game.tick();
            panel.repaint();
        }).start();
    }

    /*
     Builds the key map for one player's movement keys.
     Pairs each direction with the key code that should trigger it.
     */
    private static Map<Direction, Integer> keys(int up, int down, int left, int right) {
        Map<Direction, Integer> keys = new EnumMap<>(Direction.class);
        keys.put(Direction.UP, up);
        keys.put(Direction.DOWN, down);
        keys.put(Direction.LEFT, left);
        keys.put(Direction.RIGHT, right);
        return keys;
    }
}

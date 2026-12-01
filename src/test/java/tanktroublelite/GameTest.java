package tanktroublelite;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tanktroublelite.game.Game;
import tanktroublelite.game.GameEventListener;
import tanktroublelite.game.GameSettings;
import tanktroublelite.game.Player;
import tanktroublelite.game.Scoreboard;
import tanktroublelite.game.SpawnPolicy;
import tanktroublelite.maze.Direction;
import tanktroublelite.maze.Maze;
import tanktroublelite.maze.MazeBuilder;
import tanktroublelite.maze.MazeProvider;
import tanktroublelite.strategy.BasicRightMovementStrategy;
import tanktroublelite.strategy.KeyboardMovementStrategy;
import tanktroublelite.strategy.MovementStrategy;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    /*Listener that records every event it receives. */
    private static class RecordingListener implements GameEventListener {
        int roundsStarted;
        final List<Optional<Player>> results = new ArrayList<>();

        @Override
        public void onRoundStarted(Maze maze) {
            roundsStarted++;
        }

        @Override
        public void onRoundEnded(Optional<Player> winner) {
            results.add(winner);
        }
    }

    private Maze maze;
    private Player left;
    private Player right;
    private Game game;
    private RecordingListener listener;
    private Scoreboard scoreboard;

    /* Builds a game on an open 10x10 maze with the two players on the same row, facing each other. */
    @BeforeEach
    void setUp() {
        buildGame(new MazeBuilder(10, 10).build(), new MovementStrategy[]{new KeyboardMovementStrategy(), new KeyboardMovementStrategy()},
                new Point(0, 0), new Point(5, 0));
    }

    private void buildGame(Maze mazeToUse, MovementStrategy[] strategies, Point leftSpawn, Point rightSpawn) {
        maze = mazeToUse;
        left = new Player("Left", Color.RED, strategies[0], Direction.RIGHT);
        right = new Player("Right", Color.BLUE, strategies[1], Direction.LEFT);
        MazeProvider provider = () -> maze;
        SpawnPolicy spawns = m -> Arrays.asList(leftSpawn, rightSpawn);
        game = new Game(provider, spawns, Arrays.asList(left, right), new GameSettings(3, 40, 1, 4, 3));
        listener = new RecordingListener();
        scoreboard = new Scoreboard(game.getPlayers());
        game.addListener(listener);
        game.addListener(scoreboard);
        game.startRound();
    }

    private void tickUntilRoundEnds(int maxTicks) {
        for (int i = 0; i < maxTicks && listener.results.isEmpty(); i++) {
            game.tick();
        }
    }

    @Test
    void testStartRoundSpawnsTanksAndNotifiesListeners() {
        assertEquals(1, listener.roundsStarted);
        assertEquals(0, left.getTank().getX());
        assertEquals(5, right.getTank().getX());
    }

    @Test
    void testFiringCreatesABulletInFrontOfTheTank() {
        left.requestFire();
        game.tick();

        assertEquals(1, game.getBullets().size());
        assertSame(left, game.getBullets().get(0).getOwner());
    }

    @Test
    void testOneRequestFiresOnlyOneBullet() {
        left.requestFire();
        game.tick();
        game.tick();

        assertEquals(1, game.getBullets().size());
    }

    @Test
    void testBulletLimitIsEnforced() {
        for (int i = 0; i < 6; i++) {
            left.requestFire();
            game.tick();
        }

        assertTrue(game.getBullets().size() <= 3);
    }

    @Test
    void testCannotFireIntoAWallDirectlyInFront() {
        buildGame(new MazeBuilder(10, 10).addWall(1, 0).build(),
                new MovementStrategy[]{new KeyboardMovementStrategy(), new KeyboardMovementStrategy()},
                new Point(0, 0), new Point(5, 0));

        left.requestFire();
        game.tick();

        assertTrue(game.getBullets().isEmpty());
    }

    @Test
    void testBulletHitEndsRoundAndAwardsPointToShooter() {
        left.requestFire();
        tickUntilRoundEnds(30);

        assertEquals(1, listener.results.size());
        assertSame(left, listener.results.get(0).orElseThrow(AssertionError::new));
        assertEquals(1, scoreboard.getScore(left));
        assertEquals(0, scoreboard.getScore(right));
    }

    @Test
    void testShootingYourselfGivesTheOpponentThePoint() {
        // Wall right beside the shooter's target: the bullet bounces straight back into the shooter.
        buildGame(new MazeBuilder(10, 10).addWall(3, 0).build(),
                new MovementStrategy[]{new KeyboardMovementStrategy(), new KeyboardMovementStrategy()},
                new Point(0, 0), new Point(0, 5));

        left.requestFire();
        tickUntilRoundEnds(30);

        assertSame(right, listener.results.get(0).orElseThrow(AssertionError::new));
    }

    @Test
    void testBothTanksHitAtOnceIsADraw() {
        left.requestFire();
        right.requestFire();
        tickUntilRoundEnds(30);

        assertFalse(listener.results.get(0).isPresent());
        assertEquals(0, scoreboard.getScore(left));
        assertEquals(0, scoreboard.getScore(right));
    }

    @Test
    void testNextRoundStartsAfterThePause() {
        left.requestFire();
        tickUntilRoundEnds(30);
        for (int i = 0; i < 5; i++) {
            game.tick();
        }

        assertEquals(2, listener.roundsStarted);
        assertTrue(game.getBullets().isEmpty());
        assertEquals(0, left.getTank().getX());
    }

    @Test
    void testTanksMoveOnTheirMoveTicks() {
        buildGame(new MazeBuilder(10, 10).build(),
                new MovementStrategy[]{new BasicRightMovementStrategy(), new KeyboardMovementStrategy()},
                new Point(0, 0), new Point(0, 9));

        game.tick(); // tick 0 is a move tick
        assertEquals(1, left.getTank().getX());
        game.tick();
        game.tick();
        game.tick();
        assertEquals(1, left.getTank().getX());
        game.tick(); // 4 ticks later, the next move tick
        assertEquals(2, left.getTank().getX());
    }
}

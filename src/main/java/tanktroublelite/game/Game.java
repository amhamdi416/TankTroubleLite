package tanktroublelite.game;

import tanktroublelite.maze.Maze;
import tanktroublelite.maze.MazeProvider;
import tanktroublelite.tank.Tank;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/*
Created Game class which runs the rules of the match: starting rounds, firing and moving bullets,
detecting hits, and announcing events to its listeners (Observer pattern). Its behavior each tick is
delegated to the current GameState (State pattern). Everything it depends on is injected.
*/
public class Game {
    private final MazeProvider mazeProvider;
    private final SpawnPolicy spawnPolicy;
    private final List<Player> players;
    private final GameSettings settings;
    private final List<GameEventListener> listeners = new ArrayList<>();
    private final List<Bullet> bullets = new ArrayList<>();
    private Maze maze;
    private GameState state = new RoundOverState(0);

    /*
     Creates a game from its collaborators: where mazes come from, where tanks start, who is playing, and the settings.
     The game does not start until startRound() is called.
     */
    public Game(MazeProvider mazeProvider, SpawnPolicy spawnPolicy, List<Player> players, GameSettings settings) {
        this.mazeProvider = mazeProvider;
        this.spawnPolicy = spawnPolicy;
        this.players = new ArrayList<>(players);
        this.settings = settings;
    }

    /*
     Registers a listener to be told when rounds start and end.
     The scoreboard and the display both register this way.
     */
    public void addListener(GameEventListener listener) {
        listeners.add(listener);
    }

    /*
     Returns the maze for the current round, or null before the first round has started.
     Used by the display to draw the board.
     */
    public Maze getMaze() {
        return maze;
    }

    /*
     Returns a read-only view of the players.
     Used by the display and the scoreboard.
     */
    public List<Player> getPlayers() {
        return Collections.unmodifiableList(players);
    }

    /*
     Returns a read-only view of the bullets currently in flight.
     Used by the display to draw them.
     */
    public List<Bullet> getBullets() {
        return Collections.unmodifiableList(bullets);
    }

    /*
     Returns the settings this game was created with.
     Used by the game states to read timing values.
     */
    GameSettings getSettings() {
        return settings;
    }

    /*
     Advances the game by one tick by handing the work to the current state.
     Called repeatedly by the game timer.
     */
    public void tick() {
        state.update(this);
    }

    /*
     Starts a new round: picks a maze, clears bullets, places each tank at its spawn point, and notifies listeners.
     Also called automatically when the pause after a round ends.
     */
    public void startRound() {
        maze = mazeProvider.nextMaze();
        bullets.clear();

        List<Point> spawns = spawnPolicy.spawnPoints(maze);
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            player.consumeFireRequest();
            player.spawnTank(spawns.get(i).x, spawns.get(i).y);
        }

        state = new PlayingState();
        listeners.forEach(listener -> listener.onRoundStarted(maze));
    }

    /*
     Fires a bullet for each player who asked to, if they are under the bullet limit and the cell in front of their tank is open.
     The bullet starts in the cell in front of the tank so a tank cannot shoot itself at point-blank range.
     */
    void launchBullets() {
        for (Player player : players) {
            if (player.consumeFireRequest() && bulletsInFlight(player) < settings.getMaxBulletsPerPlayer()) {
                spawnBullet(player);
            }
        }
    }

    /*
     Counts how many bullets the given player currently has in flight.
     Used to enforce the per-player bullet limit.
     */
    private long bulletsInFlight(Player player) {
        return bullets.stream().filter(bullet -> bullet.getOwner() == player).count();
    }

    /*
     Creates a bullet in front of the player's tank, travelling the way the tank faces.
     Does nothing if that cell is a wall or off the grid.
     */
    private void spawnBullet(Player player) {
        Tank tank = player.getTank();
        int bulletX = tank.getX() + tank.getFacing().getDx();
        int bulletY = tank.getY() + tank.getFacing().getDy();

        if (maze.canMoveTo(bulletX, bulletY)) {
            bullets.add(new Bullet(bulletX, bulletY, tank.getFacing(), settings.getBulletLifetimeTicks(), player));
        }
    }

    /*
     Moves every tank one step according to its movement strategy.
     Walls and edges are handled by the tanks themselves.
     */
    void advanceTanks() {
        for (Player player : players) {
            player.getTank().move(maze);
        }
    }

    /*
     Removes bullets that ran out of time, then moves the rest one step.
     Expired bullets are removed at the start so a bullet's final position can still score a hit.
     */
    void advanceBullets() {
        bullets.removeIf(Bullet::isExpired);
        for (Bullet bullet : bullets) {
            bullet.advance(maze);
        }
    }

    /*
     Ends the round if any tank shares a cell with a bullet, and reports whether it did.
     The states use the result to stop processing the rest of the tick.
     */
    boolean endRoundIfTankHit() {
        List<Player> hitPlayers = players.stream()
                .filter(this::isHit)
                .collect(Collectors.toList());

        if (hitPlayers.isEmpty()) {
            return false;
        }
        endRound(hitPlayers);
        return true;
    }

    /*
     Returns true if any bullet is in the same cell as the player's tank.
     Any bullet counts, including the player's own bounced shots.
     */
    private boolean isHit(Player player) {
        Tank tank = player.getTank();
        return bullets.stream()
                .anyMatch(bullet -> bullet.getX() == tank.getX() && bullet.getY() == tank.getY());
    }

    /*
     Finishes the round: the single surviving player wins (or nobody on a draw), listeners are notified,
     and the game switches to the pause state before the next round.
     */
    private void endRound(List<Player> hitPlayers) {
        List<Player> survivors = players.stream()
                .filter(player -> !hitPlayers.contains(player))
                .collect(Collectors.toList());
        Optional<Player> winner = survivors.size() == 1 ? Optional.of(survivors.get(0)) : Optional.empty();

        state = new RoundOverState(settings.getRoundOverTicks());
        listeners.forEach(listener -> listener.onRoundEnded(winner));
    }
}

package tanktroublelite.ui;

import tanktroublelite.game.Bullet;
import tanktroublelite.game.Game;
import tanktroublelite.game.GameEventListener;
import tanktroublelite.game.Player;
import tanktroublelite.game.Scoreboard;
import tanktroublelite.maze.Direction;
import tanktroublelite.maze.Maze;
import tanktroublelite.tank.Tank;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyListener;
import java.util.List;
import java.util.Optional;

/*
Created GamePanel class which draws the game with Java 2D (maze walls, tanks, bullets, scores and messages)
as simple geometric shapes. It is also an Observer: the game tells it when rounds start and end so it can
show the result message. It only reads from the Game; it never changes game state.
*/
public class GamePanel extends JPanel implements GameEventListener {
    private static final int HUD_HEIGHT = 60;
    private static final Color FLOOR_COLOR = new Color(238, 238, 232);
    private static final Color GRID_COLOR = new Color(220, 220, 212);
    private static final Color WALL_COLOR = new Color(70, 70, 78);

    private final Game game;
    private final Scoreboard scoreboard;
    private final String controlsHint;
    private String message = "";
    private int cellSize;
    private int originX;
    private int originY;

    /*
     Creates the panel for the given game, scoreboard, and keyboard handler, and shows the given controls hint.
     The panel must have keyboard focus for the key listener to receive key presses.
     */
    public GamePanel(Game game, Scoreboard scoreboard, KeyListener input, String controlsHint) {
        this.game = game;
        this.scoreboard = scoreboard;
        this.controlsHint = controlsHint;
        setPreferredSize(new Dimension(600, 600 + HUD_HEIGHT));
        setBackground(Color.WHITE);
        setFocusable(true);
        addKeyListener(input);
    }

    /*
     Clears the result message when a new round begins.
     Part of the Observer pattern: the game calls this automatically.
     */
    @Override
    public void onRoundStarted(Maze maze) {
        message = "";
    }

    /*
     Sets the message announcing the round's winner, or a draw.
     Part of the Observer pattern: the game calls this automatically.
     */
    @Override
    public void onRoundEnded(Optional<Player> winner) {
        message = winner.map(player -> player.getName() + " wins the round!").orElse("Draw!");
    }

    /*
     Draws the whole game: maze, tanks, bullets, the score bar, and any message.
     Called by Swing whenever the panel is repainted.
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g2 = (Graphics2D) graphics.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        Maze maze = game.getMaze();
        updateLayout(maze);
        drawMaze(g2, maze);
        game.getPlayers().forEach(player -> drawTank(g2, player));
        game.getBullets().forEach(bullet -> drawBullet(g2, bullet));
        drawHud(g2);
        drawMessage(g2, maze);
        g2.dispose();
    }

    /*
     Works out the cell size and top-left corner so the maze fits the window and stays centered.
     Lets mazes of different sizes fill the same window.
     */
    private void updateLayout(Maze maze) {
        int availableHeight = getHeight() - HUD_HEIGHT;
        cellSize = Math.max(1, Math.min(getWidth() / maze.getWidth(), availableHeight / maze.getHeight()));
        originX = (getWidth() - cellSize * maze.getWidth()) / 2;
        originY = HUD_HEIGHT + (availableHeight - cellSize * maze.getHeight()) / 2;
    }

    /*
     Draws the floor, grid lines, and wall cells of the maze.
     Walls are filled squares.
     */
    private void drawMaze(Graphics2D g2, Maze maze) {
        g2.setColor(FLOOR_COLOR);
        g2.fillRect(originX, originY, cellSize * maze.getWidth(), cellSize * maze.getHeight());

        for (int x = 0; x < maze.getWidth(); x++) {
            for (int y = 0; y < maze.getHeight(); y++) {
                g2.setColor(maze.isWall(x, y) ? WALL_COLOR : GRID_COLOR);
                if (maze.isWall(x, y)) {
                    g2.fillRect(originX + x * cellSize, originY + y * cellSize, cellSize, cellSize);
                } else {
                    g2.drawRect(originX + x * cellSize, originY + y * cellSize, cellSize, cellSize);
                }
            }
        }
    }

    /*
     Draws a player's tank as a colored rounded square with a barrel pointing the way it faces.
     The barrel direction comes from the Direction's x/y offsets, so no switch is needed.
     */
    private void drawTank(Graphics2D g2, Player player) {
        Tank tank = player.getTank();
        Direction facing = tank.getFacing();
        int padding = Math.max(2, cellSize / 8);
        int left = originX + tank.getX() * cellSize;
        int top = originY + tank.getY() * cellSize;
        int centerX = left + cellSize / 2;
        int centerY = top + cellSize / 2;

        g2.setColor(player.getColor());
        g2.fillRoundRect(left + padding, top + padding, cellSize - 2 * padding, cellSize - 2 * padding,
                cellSize / 4, cellSize / 4);

        g2.setColor(player.getColor().darker().darker());
        g2.setStroke(new BasicStroke(Math.max(3f, cellSize / 6f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(centerX, centerY,
                centerX + facing.getDx() * (cellSize / 2 - 2),
                centerY + facing.getDy() * (cellSize / 2 - 2));
        g2.fillOval(centerX - cellSize / 6, centerY - cellSize / 6, cellSize / 3, cellSize / 3);
        g2.setStroke(new BasicStroke(1f));
    }

    /*
     Draws a bullet as a small dark circle in the middle of its cell.
     Bullets are round pellets, as described in the project proposal.
     */
    private void drawBullet(Graphics2D g2, Bullet bullet) {
        int radius = Math.max(3, cellSize / 7);
        int centerX = originX + bullet.getX() * cellSize + cellSize / 2;
        int centerY = originY + bullet.getY() * cellSize + cellSize / 2;
        g2.setColor(Color.BLACK);
        g2.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
    }

    /*
     Draws each player's name and round wins across the top, plus the controls hint underneath.
     Scores come from the scoreboard observer.
     */
    private void drawHud(Graphics2D g2) {
        List<Player> players = game.getPlayers();
        int columnWidth = getWidth() / players.size();

        g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            g2.setColor(player.getColor());
            g2.drawString(player.getName() + ": " + scoreboard.getScore(player), i * columnWidth + 20, 28);
        }

        g2.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        g2.setColor(Color.GRAY);
        g2.drawString(controlsHint, 20, 49);
    }

    /*
     Draws the round result message in the middle of the maze, if there is one.
     The message is empty while a round is being played.
     */
    private void drawMessage(Graphics2D g2, Maze maze) {
        if (message.isEmpty()) {
            return;
        }
        int mazeWidth = cellSize * maze.getWidth();
        int mazeHeight = cellSize * maze.getHeight();

        g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 34));
        FontMetrics metrics = g2.getFontMetrics();
        int textWidth = metrics.stringWidth(message);
        int boxWidth = textWidth + 60;
        int boxHeight = 70;
        int boxX = originX + (mazeWidth - boxWidth) / 2;
        int boxY = originY + (mazeHeight - boxHeight) / 2;

        g2.setColor(new Color(0, 0, 0, 170));
        g2.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 24, 24);
        g2.setColor(Color.WHITE);
        g2.drawString(message, boxX + 30, boxY + (boxHeight + metrics.getAscent()) / 2 - 6);
    }
}

package tanktroublelite.game;

import tanktroublelite.maze.Direction;
import tanktroublelite.strategy.MovementStrategy;
import tanktroublelite.tank.Tank;

import java.awt.Color;

/*
Created Player class which ties together a player's name, color, movement strategy, and current tank.
A new tank is spawned for the player at the start of every round.
*/
public class Player implements Shooter {
    private final String name;
    private final Color color;
    private final MovementStrategy movementStrategy;
    private final Direction startingFacing;
    private Tank tank;
    private boolean fireRequested;

    /*
     Creates a player with the given name, display color, movement strategy, and starting facing direction.
     The strategy is injected so the same Player class works for keyboard players or computer-controlled ones.
     */
    public Player(String name, Color color, MovementStrategy movementStrategy, Direction startingFacing) {
        this.name = name;
        this.color = color;
        this.movementStrategy = movementStrategy;
        this.startingFacing = startingFacing;
    }

    /*
     Returns the player's name.
     Shown on the scoreboard and in round result messages.
     */
    public String getName() {
        return name;
    }

    /*
     Returns the color used to draw this player's tank and score.
     Lets the display tell the two players apart.
     */
    public Color getColor() {
        return color;
    }

    /*
     Returns the player's tank for the current round.
     This is null until the first round has started.
     */
    public Tank getTank() {
        return tank;
    }

    /*
     Creates a fresh tank for this player at the given cell.
     Called at the start of each round so every round begins from the spawn point.
     */
    public void spawnTank(int x, int y) {
        tank = new Tank(x, y, movementStrategy, startingFacing);
    }

    /*
     Marks that the player wants to fire a bullet.
     The request is picked up by the game on its next tick.
     */
    @Override
    public void requestFire() {
        fireRequested = true;
    }

    /*
     Returns whether a fire request is waiting and clears it.
     The game calls this once per tick so each key press produces at most one shot.
     */
    public boolean consumeFireRequest() {
        boolean requested = fireRequested;
        fireRequested = false;
        return requested;
    }
}

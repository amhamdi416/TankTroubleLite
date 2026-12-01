package tanktroublelite.game;

/* Created GameSettings class which groups the tunable numbers for a game (bullet limits, speeds,
   and pauses) in one place so they can be injected into Game instead of being hard-coded in it. */
public class GameSettings {
    private final int maxBulletsPerPlayer;
    private final int bulletLifetimeTicks;
    private final int bulletMoveInterval;
    private final int tankMoveInterval;
    private final int roundOverTicks;

    /*
     Creates settings with the given limits. A tank moves once every tankMoveInterval ticks,
     while bullets move every tick, which makes bullets faster than tanks.
     */
    public GameSettings(int maxBulletsPerPlayer, int bulletLifetimeTicks, int bulletMoveInterval,
                        int tankMoveInterval, int roundOverTicks) {
        this.maxBulletsPerPlayer = maxBulletsPerPlayer;
        this.bulletLifetimeTicks = bulletLifetimeTicks;
        this.bulletMoveInterval = bulletMoveInterval;
        this.tankMoveInterval = tankMoveInterval;
        this.roundOverTicks = roundOverTicks;
    }

    /*
    Returns the settings used for normal play: 3 bullets per player, 40 bullet steps of life,
    a tank step every 4 ticks, a bullet step every 2 ticks, and a 50 tick pause between rounds.
    At 20 ticks per second that is about 5 tank cells and 10 bullet cells per second.
 */
    public static GameSettings defaults() {
        return new GameSettings(3, 40, 2, 4, 50);   // 2 = bullets move every 2nd tick
    }
    /*
     Returns how many bullets one player may have in flight at once.
     Stops players from spamming shots.
     */
    public int getMaxBulletsPerPlayer() {
        return maxBulletsPerPlayer;
    }

    /*
     Returns how many ticks a bullet lives before disappearing.
     Prevents bullets from bouncing around forever.
     */
    public int getBulletLifetimeTicks() {
        return bulletLifetimeTicks;
    }

    /*
     Returns how many ticks pass between tank steps.
     Higher numbers make tanks slower.
     */
    public int getTankMoveInterval() {
        return tankMoveInterval;
    }

    /*
     Returns how many ticks the result is shown before the next round starts.
     Gives players a moment to see who won.
     */
    public int getRoundOverTicks() {
        return roundOverTicks;
    }

    /*
    Returns how many ticks pass between bullet steps.
    Higher numbers make bullets slower.
    */
    public int getBulletMoveInterval() {
        return bulletMoveInterval;
    }
}

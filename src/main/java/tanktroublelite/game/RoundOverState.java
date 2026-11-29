package tanktroublelite.game;

/*
Created RoundOverState class (State pattern) which pauses the game for a short time after a
round ends, then asks the Game to start the next round.
*/
class RoundOverState implements GameState {
    private int ticksLeft;

    /*
     Creates a pause lasting the given number of ticks.
     A value of 0 starts the next round on the very next tick.
     */
    RoundOverState(int ticks) {
        this.ticksLeft = ticks;
    }

    /*
     Counts down the pause and starts a new round when it runs out.
     Nothing moves during the pause, so the final positions stay visible.
     */
    @Override
    public void update(Game game) {
        ticksLeft--;
        if (ticksLeft <= 0) {
            game.startRound();
        }
    }
}

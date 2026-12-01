package tanktroublelite.game;

/*
Created PlayingState class (State pattern) which handles a tick while a round is in progress:
firing, moving tanks, moving bullets, and checking for hits.
*/
class PlayingState implements GameState {
    private int ticks;

    /*
     Fires requested bullets, moves tanks on their move ticks, moves bullets, and ends the round if a tank was hit.
     Hits are checked after tanks move and again after bullets move so fast bullets cannot pass through a tank.
     */
    @Override
    public void update(Game game) {
        int tick = ticks++;
        game.launchBullets();

        if (tick % game.getSettings().getTankMoveInterval() == 0) {
            game.advanceTanks();
            if (game.endRoundIfTankHit()) {
                return;
            }
        }

        if (tick % game.getSettings().getBulletMoveInterval() == 0) {
            game.advanceBullets();
            game.endRoundIfTankHit();
        }
    }
}

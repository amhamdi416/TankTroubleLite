package tanktroublelite.game;

/*
Created GameState interface (State pattern) so the Game can behave differently depending on
whether a round is being played or has just ended, without if/else checks in the game loop. \
*/
interface GameState {
    /*
     Runs one tick of the game according to this state's rules.
     States may replace the game's current state when something changes (for example, a round ending).
     */
    void update(Game game);
}

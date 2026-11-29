package tanktroublelite.game;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/*
Created Scoreboard class (an Observer) which listens for finished rounds and
keeps track of how many rounds each player has won.
*/
public class Scoreboard implements GameEventListener {
    private final Map<Player, Integer> scores = new LinkedHashMap<>();

    /*
     Creates a scoreboard with every given player starting at zero.
     The players are the same ones registered with the game.
     */
    public Scoreboard(List<Player> players) {
        for (Player player : players) {
            scores.put(player, 0);
        }
    }

    /*
     Awards a point to the round's winner; a draw awards nothing.
     Called automatically by the game whenever a round ends.
     */
    @Override
    public void onRoundEnded(Optional<Player> winner) {
        winner.ifPresent(player -> scores.merge(player, 1, Integer::sum));
    }

    /*
     Returns how many rounds the given player has won.
     Used by the display to draw the score.
     */
    public int getScore(Player player) {
        return scores.getOrDefault(player, 0);
    }
}

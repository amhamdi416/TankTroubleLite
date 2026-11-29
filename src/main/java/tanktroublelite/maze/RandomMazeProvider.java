package tanktroublelite.maze;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/*
Created RandomMazeProvider class which picks one of the preconstructed maze layouts at random
each round. The layouts and the Random source are injected, which keeps the class easy to test.
*/
public class RandomMazeProvider implements MazeProvider {
    private final List<Supplier<Maze>> layouts;
    private final Random random;

    /*
     Creates a provider that chooses randomly from the given maze layouts.
     Rejects an empty list, since there would be nothing to choose from.
     */
    public RandomMazeProvider(List<Supplier<Maze>> layouts, Random random) {
        if (layouts.isEmpty()) {
            throw new IllegalArgumentException("At least one maze layout is required.");
        }
        this.layouts = new ArrayList<>(layouts);
        this.random = random;
    }

    /*
     Builds and returns a randomly chosen maze layout.
     Called by the game at the start of every round.
     */
    @Override
    public Maze nextMaze() {
        return layouts.get(random.nextInt(layouts.size())).get();
    }
}

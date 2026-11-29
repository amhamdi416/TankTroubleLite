package tanktroublelite;

import org.junit.jupiter.api.Test;
import tanktroublelite.maze.Maze;
import tanktroublelite.maze.MazeBuilder;
import tanktroublelite.maze.RandomMazeProvider;

import java.util.Collections;
import java.util.Random;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.*;

class RandomMazeProviderTest {

    @Test
    void testReturnsTheOnlyLayout() {
        Supplier<Maze> only = () -> new MazeBuilder(4, 4).build();
        RandomMazeProvider provider = new RandomMazeProvider(Collections.singletonList(only), new Random(1));

        assertEquals(4, provider.nextMaze().getWidth());
    }

    @Test
    void testRejectsEmptyLayoutList() {
        assertThrows(IllegalArgumentException.class, () ->
                new RandomMazeProvider(Collections.emptyList(), new Random()));
    }
}

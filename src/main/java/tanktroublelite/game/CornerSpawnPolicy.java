package tanktroublelite.game;

import tanktroublelite.maze.Maze;

import java.awt.Point;
import java.util.Arrays;
import java.util.List;

/*
Created CornerSpawnPolicy class which starts the first player in the top-left corner
and the second player in the bottom-right corner, as far apart as possible.
*/
public class CornerSpawnPolicy implements SpawnPolicy {
    /*
     Returns the top-left and bottom-right cells of the maze.
     All of the preset layouts keep these corners free of walls.
     */
    @Override
    public List<Point> spawnPoints(Maze maze) {
        return Arrays.asList(
                new Point(0, 0),
                new Point(maze.getWidth() - 1, maze.getHeight() - 1));
    }
}

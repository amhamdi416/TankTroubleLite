package tanktroublelite.game;

import tanktroublelite.maze.Maze;

import java.awt.Point;
import java.util.List;

/* Created SpawnPolicy interface which decides where tanks start in a given maze, so the
   Game does not have to hard-code starting positions. */
public interface SpawnPolicy {
    /*
     Returns one starting cell per player for the given maze, in player order.
     Implementations must return open (non-wall) cells inside the maze.
     */
    List<Point> spawnPoints(Maze maze);
}

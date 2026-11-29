package tanktroublelite.maze;

/*
Created MazeProvider interface so the game can ask for "the next maze" without knowing
how it is chosen. Different providers (random, sequential, fixed for testing) can be injected.
*/
public interface MazeProvider {
    /*
     Returns the maze to use for the next round.
     Implementations decide how the layout is chosen.
     */
    Maze nextMaze();
}

package tanktroublelite.strategy;

import tanktroublelite.maze.Direction;

/*
Created DirectionalInput interface which describes anything that can be told a direction
is being pressed or released. Input commands depend on this abstraction instead of on a
specific movement strategy class. */
public interface DirectionalInput {
    /*
     Notifies the input that the given direction has started being held.
     The most recently pressed direction takes priority.
     */
    void press(Direction direction);

    /*
     Notifies the input that the given direction is no longer being held.
     Movement stops (or falls back to another held direction) once released.
     */
    void release(Direction direction);
}

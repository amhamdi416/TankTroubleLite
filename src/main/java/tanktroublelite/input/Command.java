package tanktroublelite.input;

/*
Created Command interface (Command pattern) which wraps a single action, such as "start moving up"
or "fire", as an object. Key presses are mapped to commands instead of being handled in if/else chains.
*/
@FunctionalInterface
public interface Command {
    /*
     Performs the action this command represents.
     Called by the input handler when the bound key is pressed or released.
     */
    void execute();
}

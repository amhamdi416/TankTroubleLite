package tanktroublelite.input;

import tanktroublelite.game.Shooter;

/* Created FireCommand class (Command pattern) which asks a shooter to fire a bullet. */
public class FireCommand implements Command {
    private final Shooter shooter;

    /*
     Creates a command that fires for the given shooter.
     The shooter is injected so the command does not depend on the Player class.
     */
    public FireCommand(Shooter shooter) {
        this.shooter = shooter;
    }

    /*
     Requests a shot from the shooter.
     Run when the fire key goes down.
     */
    @Override
    public void execute() {
        shooter.requestFire();
    }
}

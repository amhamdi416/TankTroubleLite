package tanktroublelite.game;

/*
Created Shooter interface which describes anything that can be asked to fire a bullet.
Fire commands depend on this abstraction rather than on the Player class.
*/
public interface Shooter {
    /*
     Asks the shooter to fire a bullet on the next game tick.
     The game decides whether the shot is actually allowed (for example, the bullet limit).
     */
    void requestFire();
}

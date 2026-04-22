package ducks;

import interfaces.Duck;

/**
 * StuffedDuck: A decorative duck that can only sit still
 */
public class StuffedDuck implements Duck {

    @Override
    public void swim() {
        System.out.println("🦆 Stuffed duck is sitting on the shelf, cannot move...");
    }
}

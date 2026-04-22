package ducks;

import interfaces.Duck;
import interfaces.Quack;

/**
 * RubberDuck: A duck that can quack but cannot fly
 */
public class RubberDuck implements Duck, Quack {

    @Override
    public void swim() {
        System.out.println("🦆 Rubber duck is bobbing in the water...");
    }

    @Override
    public void quack() {
        System.out.println("🔊 Rubber duck says: Squeak squeak!");
    }
}

package ducks;

import interfaces.Duck;
import interfaces.Quack;

/**
 * PlasticDuck: A duck that can quack but cannot fly
 */
public class PlasticDuck implements Duck, Quack {

    @Override
    public void swim() {
        System.out.println("🦆 Plastic duck is floating in the bathtub...");
    }

    @Override
    public void quack() {
        System.out.println("🔊 Plastic duck says: Squeak! Squeak!");
    }
}

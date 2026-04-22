package ducks;

import interfaces.Duck;

/**
 * WoodenDuck: A duck that can swim but cannot fly or quack
 */
public class WoodenDuck implements Duck {

    @Override
    public void swim() {
        System.out.println("🦆 Wooden duck is sitting silently in the water...");
    }
}

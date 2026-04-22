package ducks;

import interfaces.Duck;
import interfaces.Fly;
import interfaces.Quack;

/**
 * RealDuck: A duck that can fly and quack
 */
public class RealDuck implements Duck, Fly, Quack {

    public void swim() {
        System.out.println("Real duck is swimming...");
    }

    public void fly() {
        System.out.println("Real duck is flying high in the sky!");
    }

    public void quack() {
        System.out.println("Real duck says: Quack! Quack!");
    }
}

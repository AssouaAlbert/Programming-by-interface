import ducks.*;
import interfaces.*;

/**
 * Main class demonstrating Programming by Interface (Duck Typing)
 * This program shows how the Duck interface allows different duck types
 * to be treated polymorphically while having different capabilities
 */
public class DuckProgram {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("PROGRAMMING BY INTERFACE - DUCK EXAMPLE");
        System.out.println("=".repeat(60));

        // Create different types of ducks
        Duck realDuck = new RealDuck();
        Duck plasticDuck = new PlasticDuck();
        Duck woodenDuck = new WoodenDuck();
        Duck rubberDuck = new RubberDuck();
        Duck stuffedDuck = new StuffedDuck();

        System.out.println("\n--- All Ducks Swimming ---");
        makeAllDucksSwim(realDuck, plasticDuck, woodenDuck, rubberDuck, stuffedDuck);

        System.out.println("\n--- Making Flyable Ducks Fly ---");
        makeDuckFly((RealDuck) realDuck);

        System.out.println("\n--- Making Quackable Ducks Quack ---");
        makeDuckQuack((RealDuck) realDuck);
        makeDuckQuack((PlasticDuck) plasticDuck);
        makeDuckQuack((RubberDuck) rubberDuck);

        System.out.println("\n--- Polymorphic Behavior Demonstration ---");
        demonstratePolymorphism();

        System.out.println("\n" + "=".repeat(60));
    }

    /**
     * Method demonstrating polymorphism with Duck interface
     * All ducks can be treated as Duck type, but each has different behaviors
     */
    public static void makeAllDucksSwim(Duck... ducks) {
        for (Duck duck : ducks) {
            duck.swim();
        }
    }

    /**
     * Method that only works with Flyable ducks
     */
    public static void makeDuckFly(Fly flyableDuck) {
        flyableDuck.fly();
    }

    /**
     * Overloaded method for RealDuck
     */
    public static void makeDuckQuack(RealDuck duck) {
        duck.quack();
    }

    /**
     * Overloaded method for PlasticDuck
     */
    public static void makeDuckQuack(PlasticDuck duck) {
        duck.quack();
    }

    /**
     * Overloaded method for RubberDuck
     */
    public static void makeDuckQuack(RubberDuck duck) {
        duck.quack();
    }

    /**
     * Demonstrates polymorphism by treating different duck types
     * uniformly through the Duck interface
     */
    public static void demonstratePolymorphism() {
        Duck[] allDucks = {
            new RealDuck(),
            new PlasticDuck(),
            new WoodenDuck(),
            new RubberDuck(),
            new StuffedDuck()
        };

        System.out.println("Processing all ducks polymorphically:");
        for (int i = 0; i < allDucks.length; i++) {
            System.out.println("\nDuck #" + (i + 1) + ":");
            allDucks[i].swim();

            // Check if duck can fly
            if (allDucks[i] instanceof Fly) {
                ((Fly) allDucks[i]).fly();
            } else {
                System.out.println("⚠ Cannot fly");
            }

            // Check if duck can quack
            if (allDucks[i] instanceof Quack) {
                ((Quack) allDucks[i]).quack();
            } else {
                System.out.println("⚠ Cannot quack");
            }
        }
    }
}

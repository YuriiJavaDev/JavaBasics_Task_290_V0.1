package com.yurii.pavlenko;

/**
 * Entry point for demonstrating dynamic polymorphism in a family hierarchy.
 */
public class FamilyLauncherApp {

    public static void main(String[] args) {
        /**
         * Polymorphism in action:
         * We use a Parent reference to point to a Child object.
         */
        Parent person = new Child();

        /**
         * Dynamic Method Dispatch:
         * At runtime, Java sees that 'person' is actually a Child,
         * so it calls Child's greet() method.
         */
        person.greet();
    }
}
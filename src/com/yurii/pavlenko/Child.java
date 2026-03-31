package com.yurii.pavlenko;

/**
 * Subclass representing a child that provides its own specific greeting.
 */
public class Child extends Parent {

    /**
     * Overrides the parent's greeting with a child-specific one.
     */
    @Override
    public void greet() {
        System.out.println("Hello from Child");
    }
}
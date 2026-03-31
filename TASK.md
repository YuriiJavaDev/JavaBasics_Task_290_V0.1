### Imagine you're building a system where family members greet each other differently depending on their role.

#### - Start with a Parent class, which has a public void greet() method that prints "Hello from Parent." This is the standard greeting from a parent.

#### - Then create a Child class that inherits from Parent. A child, of course, adopts some mannerisms, but can also have its own unique greeting! Override the greet() method in the Child class, also with the public access modifier, so it prints "Hello from Child."

#### - In your main method, create a variable of type Parent, but assign it an instance of the Child class (that is, Parent person = new Child();). Then call the greet() method through this person variable. Consider what output you expect to see. Your program should print "Hello from Child," demonstrating that the more specific behavior of the child takes precedence.

```java
public class FamilyLauncherApp {
    
public static void main(String[] args) {
    // Polymorphism: a variable of type Parent refers to an object of type Child
    Parent person = new Child();

    // Dynamic polymorphism: the version of the method from the Child class is called
    person.greet(); // Expected output: "Hello from Child"
    }
}
```

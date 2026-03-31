# Family Greetings: Dynamic Polymorphism (JavaBasics_Task_290_V0.1)

## 📖 Description
This project demonstrates one of the most powerful features of Java: **Dynamic Polymorphism**. By declaring a variable of type `Parent` and assigning it an instance of `Child`, we show how the Java Virtual Machine (JVM) determines which method to execute at runtime. Even though the reference is generic (`Parent`), the actual behavior is specific to the object (`Child`). This "late binding" allows developers to write flexible code that can handle new subclasses without changing the existing logic.

## 📋 Requirements Compliance
- **Polymorphic Reference**: Assigned a `Child` object to a `Parent` type variable.
- **Method Overriding**: Correctly redefined the `greet()` method in the subclass.
- **Runtime Resolution**: Proven that the JVM calls the subclass method based on the actual object type.
- **Access Modifier Consistency**: Maintained `public` visibility in both classes to satisfy inheritance rules.
- **Clean Architecture**: Isolated the family logic from the `FamilyLauncherApp` entry point.

## 🚀 Architectural Stack
- Java 8+ (Inheritance, Dynamic Method Dispatch, Polymorphism)

## 🏗️ Implementation Details
- **Parent**: The superclass providing a base greeting.
- **Child**: The subclass that overrides the greeting with specialized behavior.
- **FamilyLauncherApp**: The bootstrap class demonstrating polymorphic calls.

## 📋 Expected result
```text
Hello from Child
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_290/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── Parent.java
    │                 ├── Child.java
    │                 └── FamilyLauncherApp.java
    ├── TASK.md
    ├── THEORY.md    
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class FamilyLauncherApp {

    public static void main(String[] args) {

        Parent person = new Child();

        person.greet();
    }
}
```
```java
package com.yurii.pavlenko;

public class Parent {

    public void greet() {
        System.out.println("Hello from Parent");
    }
}
```
```java
package com.yurii.pavlenko;

public class Child extends Parent {

    @Override
    public void greet() {
        System.out.println("Hello from Child");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)

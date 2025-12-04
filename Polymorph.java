package OOPS;

public class Polymorph {
    public static void main(String[] args) {
        // Calculator calc = new Calculator();
        // System.out.println("Sum of 2 integers: " + calc.add(5, 10));
        // System.out.println("Sum of 2 floats: " + calc.add(5.1f, 10.7f));
        // System.out.println("Sum of 3 integers: " + calc.add(5, 10, 15));

        Deer d = new Deer();
        d.eat();
    }
}

class Animal{
    void eat(){
        System.out.println("Animal is eating.");
    }
}

class Deer extends Animal{
    void eat(){
        System.out.println("deer is eating grass.");
    }
}

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    float add(float a, float b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}




// Polymorphism
// Polymorphism is a feature of OOP that allows objects of different classes to be treated as objects of a common superclass.
// It is achieved through method overriding and interfaces.
// There are two types of polymorphism in Java:
// 1. Compile-time polymorphism (method overloading)
// 2. Runtime polymorphism (method overriding)

// Polymorphism allows methods to do different things based on the object it is acting upon.
// For example, a method that takes an Animal parameter can accept any subclass of Animal (e.g., Dog, Cat, Fish) and behave differently based on the actual object type.
// This is known as dynamic method dispatch.

//type of polymorphism
// 1. Compile-time polymorphism (method overloading)  --- achieved by method overloading --Static
// 2. Runtime polymorphism (method overriding) --- achieved by method overriding --Dynamic

// Method Overloading -- Compile-time Polymorphism
// Method overloading is a feature that allows a class to have more than one method with the same name, as long as their parameter lists are different.
// This is an example of compile-time polymorphism, as the method to be called is determined at compile time based on the method signature.
// Method overloading allows methods to have the same name but different parameter lists (type, number, or both).
// This enables the creation of multiple methods that perform similar but slightly different tasks.

// Method Overriding -- Runtime Polymorphism
// Method overriding is a feature that allows a subclass to provide a specific implementation of a method that is already defined in its superclass.
// This is an example of runtime polymorphism, as the method to be called is determined at runtime based on the actual object type.
// Method overriding allows a subclass to provide a different implementation of a method that is already defined in its superclass.
// This enables the creation of more specific behaviors in subclasses while maintaining a consistent interface.

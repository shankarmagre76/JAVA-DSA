package OOPS;

// import Strings.Ch;

public class Abstraction {
    public static void main(String[] args) {
        // Horse horse = new Horse();
        // horse.eat();
        // horse.walk();
        // horse.changeColor("DarkBrown");
        // System.out.println(horse.color);

        // Chicken chicken = new Chicken();
        // chicken.eat();
        // chicken.walk();

        Mustang myhorse = new Mustang();
        myhorse.eat();
        // myhorse.walk();
        // myhorse.changeColor("DarkGray");
        // System.out.println(myhorse.color);
    }
}

abstract class Animal {
    String color;

    Animal(){
        // color = "brown"; 
        System.out.println("Constructor of Animal called");
    }
    void eat() { // concrete method
        System.out.println("This animal eats food.");
    }

    abstract void walk();
}

class Horse extends Animal {
    Horse(){
        System.out.println("Constructor of Horse called");
    }
    void changeColor(String newColor) {
        color = "DarkBrown";
    }
    void walk() {
        System.out.println("The horse gallops on all fours.");
    }
}
class Mustang extends Horse {
    Mustang() {
        // color = "DarkGray";
        System.out.println("Constructor of Mustang called");
    }
    // void walk() {
    //     System.out.println("The mustang runs swiftly across the plains.");
    // }
}

class Chicken extends Animal {
    void walk() {
        System.out.println("The chicken walks on two legs.");
    }
}

// Abstraction in Java
// Abstraction is a fundamental concept in OOP that focuses on hiding the implementation details and exposing only the essential features of an object.
// It helps in reducing complexity and increasing efficiency by allowing the programmer to work at a higher level of abstraction.
// In Java, abstraction can be achieved using abstract classes and interfaces.
// its hiding the implementation details and showing only the essential features.
// This allows the programmer to focus on the interactions at a higher level without needing to understand the intricate details of the implementation.

// Abstract Classes
// cannot create instances
// An abstract class is a class that cannot be instantiated and may contain abstract methods (methods without a body) as well as concrete methods (methods with a body).
// Abstract classes are used to provide a base for subclasses to build upon and implement the abstract methods.
// They allow for a common interface while still enabling specific implementations in derived classes.
// can have constructors
// can have abstract methods/ non-abstract methods

//Types of Abstraction
// 1. Data Abstraction
// 2. Control Abstraction

// how to use
// ABSTRACT CLASS
// INTERFACE
package OOPS;

public class Super {
    public static void main(String[] args) {
        Horse horse = new Horse();
        System.out.println("Horse color: " + horse.color);
    }
}

class Animal {
    String color;
    Animal(){
        System.out.println("Animal constructor called");
    }
}

class Horse extends Animal {
    Horse(){
        super.color = "brown";
        System.out.println("Horse constructor called");
    }
}

// Super Keyword in Java
// The super keyword is a reference variable used to refer to the immediate parent class object.
// It can be used to access parent class methods and constructors.
// It is commonly used in method overriding and constructor chaining.
// Super Keyword is used to refer to the immediate parent class object.
// The super keyword is mainly used in the following scenarios:
// 1. Accessing Parent Class Methods
// 2. Accessing Parent Class Constructors
// 3. Accessing Parent Class Variables


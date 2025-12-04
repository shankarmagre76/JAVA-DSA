package OOPS;

public class Inherit {
    public static void main(String[] args) {
         
    }
    
}

class Animal{
    String name;
    String color;

    void eat(){
        System.out.println(name + " is eating.");
    }
    void breathe(){
        System.out.println(name + " is breathing.");
    }

}

class Mammal extends Animal{

    void walk(){
        System.out.println(name + " is walking.");
    }
}

// derived class
// class Dog extends Mammal{
//     String breed;

//     void bark(){
//         System.out.println(name + " is barking.");
//     }
// }

class Fish extends Animal{
    void swim(){
        System.out.println(name + " is swimming.");
    }
}

class Bird extends Animal{
    void fly(){
        System.out.println(name + " is flying.");
    }
}





//inheritance
// Inheritance is a mechanism in Java by which one class is allowed to inherit the features (fields and methods) of another class. The class that inherits is called the subclass (child class), and the class from which it inherits is called the superclass (parent class).
// In Java, inheritance is achieved using the extends keyword.
//  The subclass can access all the public and protected members (fields and methods) of the superclass.
//  The subclass can also override the methods of the superclass to provide its own implementation.
//  The subclass can also have its own additional fields and methods.
//  The subclass can be instantiated just like any other class.
//  The subclass can call the methods of the superclass using the super keyword.
//  The subclass can also call its own methods and fields.
//  The subclass can also access its own methods and fields directly.

//Type of Inheritance in Java
// 1. Single Inheritance
    // example: class Dog extends Animal
// 2. Multilevel Inheritance
    // example: class Puppy extends Dog
// 3. Hierarchical Inheritance
    // example: class Cat extends Animal
// 4. Multiple Inheritance (through interfaces)
    // example: class Bat extends Mammal implements Flyer
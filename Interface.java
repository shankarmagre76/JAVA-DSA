package OOPS;

public class Interface {
    public static void main(String[] args) {
        Queen q = new Queen();
        Rook r = new Rook();
        King k = new King();
        q.makeMove();
        r.makeMove();
        k.makeMove();
    }
}

interface Herbivore {
    void eatPlants();
}

interface Carnivore {
    void eatMeat();
}

class Bear implements Herbivore, Carnivore {
    public void eatPlants() {
        System.out.println("Bear eats plants.");
    }

    public void eatMeat() {
        System.out.println("Bear eats meat.");
    }

}

interface ChessPlayer {
    void makeMove();
    // String getName();
}

class Queen implements ChessPlayer {
    public void makeMove() {
        System.out.println("Queen moves diagonally. up, down, left, right -- by 4 squares");
    }
}
class Rook implements ChessPlayer {
    public void makeMove() {
        System.out.println("Rook moves in straight lines. up, down, left, right -- by any number of squares");
    }
}
class King implements ChessPlayer {
    public void makeMove() {
        System.out.println("King moves one square in any direction. up, down, left, right, diagonal-- by one square");
    }
}

// Interface
// Interface is an blueprint for classes.
// An interface in Java is a reference type, similar to a class, that can contain only constants, method signatures, default methods, static methods, and nested types.
// Interfaces cannot contain instance fields or constructors.
// They are used to achieve abstraction and multiple inheritance in Java.
// A class implements an interface, thereby inheriting the abstract methods defined in the interface.
// The implementing class must provide concrete implementations for all abstract methods of the interface.

// Types of Interfaces
// 1. Marker Interface
// 2. Functional Interface
// 3. Tagging Interface

// Multiple inheritance is a feature of OOP languages where a class can inherit characteristics and behaviors from more than one parent class.
// In Java, multiple inheritance is achieved through interfaces.
// A class can implement multiple interfaces, thereby inheriting the abstract methods defined in all of them.
// This allows for a form of multiple inheritance without the complications that arise from inheriting from multiple classes, such as the diamond problem.

// interfaces--implementation
// all methods in an interface are implicitly public and abstract
// a class that implements an interface must provide implementations for all of its methods
// if a class does not implement all methods of an interface, it must be declared abstract
// variable declarations in interfaces are implicitly public, static, and final


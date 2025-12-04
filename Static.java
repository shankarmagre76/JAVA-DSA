package OOPS;

public class Static {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("John");
        s1.roll = 101;
        // s1.schoolName = "ABC School";
        System.out.println("Student Name: " + s1.getName());
        System.out.println("Roll Number: " + s1.roll);
        System.out.println("School Name: " + s1.schoolName);
        // Student.displaySchoolName();

        Student s3 = new Student();
        s3.setName("Alice");
        s3.roll = 102;
        s3.schoolName = "ABCD School";
        System.out.println("Student Name: " + s3.getName());
        System.out.println("Roll Number: " + s3.roll);
        System.out.println("School Name: " + s3.schoolName);
    }
}

class Student {
    String name;
    int roll;

    static String schoolName    ;

    // static void displaySchoolName() {
    //     System.out.println("School Name: " + schoolName);
    // }

    void setName(String name) {
        this.name = name;
    }
    String getName() {
        return this.name;
    }
}


// static keyword in java is used to share the some variable or method of a given class
// It can be applied to variables, methods, blocks, and nested classes.
// When a variable is declared static, it is shared among all instances of the class.
// Static methods can be called without creating an instance of the class.

// Properties
// 1. Shared among all instances
// 2. Can be accessed without creating an instance
// 3. Can be used to implement singleton design pattern

// Functions
// Static methods can be defined in the class using the static keyword.
// They can be called without creating an instance of the class.
// Static methods can only access static variables and methods directly.

// Blocks
// Static blocks are used to initialize static variables.
// They are executed when the class is loaded, before any objects are created.

// nested classes
// Static nested classes can access static members of the outer class.
// They cannot access instance members of the outer class directly.

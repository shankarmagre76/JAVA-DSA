package OOPS;

public class Encap {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "AMAN";
        student.roll = 456;
        student.password = "password123";

        student.marks[0] = 100;
        student.marks[1] = 90;
        student.marks[2] = 80;

        Student student2 = new Student(student);
        student2.name = "Rohan";

        student.marks[2] = 100;
        for (int i = 0; i < 3; i++) {
            System.out.println(student2.marks[i]);
        }

    }
}

class Student {
    String name;
    int roll;
    String password;
    int marks[];

    //shallow copy constructor
    // Student(Student student){   
    //     marks = new int[3];
    //     this.name = student.name;
    //     this.roll = student.roll;
    //     // this.password = student.password;
    //     this.marks = student.marks;
    // }

    //deep copy constructor
    Student(Student student){   
        marks = new int[3];
        this.name = student.name;
        this.roll = student.roll;
        // this.password = student.password;
        for (int i = 0; i < 3; i++) {
            this.marks[i] = student.marks[i];
        }
    }

    Student(){      //non-parameterized constructor
        marks = new int[3];
        System.out.println("Constructor called");
    }
    Student(String name){              //parameterized constructor
        marks = new int[3];
        this.name = name;
    }
    Student(int roll){
        marks = new int[3];
        this.roll = roll;
    }
}


//destructors
// In Java, destructors are not explicitly defined as in C++. However, we can use the finalize() method to perform cleanup before the object is garbage collected.
//
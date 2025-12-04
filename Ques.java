public class Ques {
    public static void main(String[] args) {
        Test t = new Test();
        t.changeB();
        System.out.println("Value of b: " + Test.b + Test.a);
    }
}

class Book{
    int price;
    static int count;

    public Book(int price) {
        this.price = price;
        count++;
    }
}

class Test{
    static int a = 10;
    static int b;
    static void changeB(){
        b = a * 3;
    }
}





// Class cannot be private -- unusable
// no protected class in java
// object cant create

// parent reference == child object
// left side -- parent referance == Right side --  child object


// OOPS Components
// 1. Abstraction
// 2. Encapsulation
// 3. Inheritance
// 4. Polymorphism

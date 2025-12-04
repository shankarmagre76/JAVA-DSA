package OOPS;

public class OOPS {
    public static void main(String[] args) {
        Pen myPen = new Pen();
        myPen.setColor("Blue");
        System.out.println("Pen color: " + myPen.getColor());
        myPen.setTip(5);
        System.out.println("Pen tip: " + myPen.getTip());
    }
}
class BankAccount {
    public String username;
    private String password;

    public void setPassword(String newPassword) {
        password = newPassword;
    }

    public String getPassword() {
        return password;
    }

}

class Pen{
    private String color;
    private int tip;

    String getColor() {
        return this.color;
    }

    int getTip() {
        return this.tip;
    }

    void setColor(String newColor) {
        this.color = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
}

class Student {
    String name;
    int age;
    float percentage;

    void calcPercentage(int physics, int chemistry, int math) {
        percentage = (physics + chemistry + math) / 3.0f;
    }
}
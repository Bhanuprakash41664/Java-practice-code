package checkingClass;

public class TestClass {

    static int a = 10;
    static int b = 20;
    static int c = 30;

    static {
        System.out.println("This Is Bhanuprakash");
        displayTestClass();
    }

    static void displayTestClass() {
        System.out.println("This is " + (a + b + c));
    }

    public static void main(String[] args) {

    }
}
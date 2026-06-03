package excpetionsClasses;

import java.util.Scanner;

public class ExceptionsTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number : ");
        int a =sc.nextInt();
        System.out.println("Enter another number: ");
        int b = sc.nextInt();
        int c;
        try {
            c = a/b;
            System.out.println(c);
        } catch (ArithmeticException e) {
            System.out.println("B should not be disvisible by zero: "+e);
        }

    }
}

package staticClasses;

import java.util.Scanner;

class StaticBlockTest{
    int x =10;
    static {
        System.out.println("Static block1 is called");
    }
}
public class StaticBlocks {
    public static void main(String[] args) {
        StaticBlockTest staticBlockTest = new StaticBlockTest();
        System.out.println("Main method is called");
        Scanner sc = new Scanner(System.in);
    }
    static {
        System.out.println("Static block 2 is called");
    }
}

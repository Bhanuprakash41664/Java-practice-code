package excpetionsClasses;

public class NestCatch {
    public static void main(String[] args) {
        int a[] = {30,20,10,0,40};
        try{
            int c = a[2]/a[3];
            System.out.println("Division Results is: "+c);
            System.out.println(a[5]);
        }
        catch (ArithmeticException | ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);
        }

        System.out.println("Bye");
    }
}

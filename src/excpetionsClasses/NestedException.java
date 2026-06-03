package excpetionsClasses;

public class NestedException {
    public static void main(String[] args) {
        int a[] = {30,20,10,50,40};
        try{
            int c = a[2]/a[3];
            System.out.println("Division Results is: "+c);
            try{
                System.out.println(a[5]);
            } catch (IndexOutOfBoundsException e) {
                System.out.println(e);
            }
        }
        catch (ArithmeticException e)
        {
            System.out.println(e);
        }

        System.out.println("Bye");
    }
}

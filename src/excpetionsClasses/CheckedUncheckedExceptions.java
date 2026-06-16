package excpetionsClasses;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

class CustomeException extends Exception{
    public String toString()
    {
        return ("FILED DETAILS IS NOT FOUND");
    }
}

public class CheckedUncheckedExceptions {
    static void fun1() throws FileNotFoundException {
        FileInputStream fileInputStream = new FileInputStream("text.txt");


    }
    static void fun2() throws FileNotFoundException {

        fun1();
    }

    static void fun3() throws FileNotFoundException {

            fun2();

    }
    public static void main(String[] args)  {
        try{
            fun3();

        }
        catch (Exception e)
        {
            System.out.println(e);
        }



        System.out.println("Bhanuprakash");
    }
}

package excpetionsClasses;

public class CustomExecptionClass {
    static void meth1() throws Exception
    {
        System.out.println(10/0);
        System.out.println("Bhanuprakash");


    }
    static void meth2() throws Exception {
        meth1();

    }
    static void meth3() throws Exception {
        meth2();

    }
    public static void main(String[] args) throws Exception {
        try{
            meth3();

        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        System.out.println("praksh34");
    }
}

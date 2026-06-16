package excpetionsClasses;

class FinallyTest{
     int showDetails ()
    {
        try{
            return 12;
        }
        catch (Exception e)
        {
            System.out.println("Catch block is executed");
        }
        finally {
            System.out.println("Finally block is executed");
        }
        return 0;
    }
}

public class FinallyClasses {
    public static void main(String[] args) {
        FinallyTest finallyTest = new FinallyTest();
        int value =finallyTest.showDetails();
        System.out.println(value+" :value");

    }
}

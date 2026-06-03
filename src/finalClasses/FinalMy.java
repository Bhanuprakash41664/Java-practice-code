package finalClasses;

final class SuperFinal{
    public final void finalDisplay()
    {
        System.out.println("FINAL METHOD");
    }
}


public class FinalMy {
    final int MIN =1;
    final int NORMAL ;
    final int MAX;
    {
        NORMAL =16;
    }
    public FinalMy(int MAX)
    {
        this.MAX = MAX;
    }


    public static void main(String[] args) {
        FinalMy finalMy = new FinalMy(20);
    }
}

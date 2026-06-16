package LamdaExpressions;

@FunctionalInterface
interface MyLamdaDemo{
    public void display();

}

class UseLambda{
    public void callLambda(MyLamdaDemo ml)
    {
        ml.display();
    }
}

public class LamdaDemo {
    public static void main(String[] args) {

        UseLambda useLambda = new UseLambda();
        useLambda.callLambda(()->{
            System.out.println("bhanuprakash");
        });
    }
}

package singletonClasses;

class CoffeeMachineTest {
    int waterQuality;
    int coffeePoweder;
    int milkQuality;
   public static CoffeeMachineTest coffeeMachineTest = null;

    private CoffeeMachineTest() {
        waterQuality = 1;
        coffeePoweder = 1;
        milkQuality = 1;
    }

    public static CoffeeMachineTest getInstance()
    {
        if(coffeeMachineTest == null)
        {
            coffeeMachineTest = new CoffeeMachineTest();
        }
        return coffeeMachineTest;

    }
}
public class CoffeeMachine {
    public static void main(String[] args) {
       CoffeeMachineTest c1 = CoffeeMachineTest.getInstance();
       CoffeeMachineTest c2 = CoffeeMachineTest.getInstance();
       CoffeeMachineTest c3 = CoffeeMachineTest.getInstance();

        if(c1 == c2  && c2 ==c3)
        {
            System.out.println("SAME");
        }
    }

}
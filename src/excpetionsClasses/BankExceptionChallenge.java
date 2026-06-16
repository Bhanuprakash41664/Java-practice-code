package excpetionsClasses;

import java.util.Scanner;

class MinBalanceException extends Exception{
    public MinBalanceException(double amount)
    {
        super("With draw amount is less than actual amount: "+amount);
    }
}

public class BankExceptionChallenge {

    static double currentBalance = 100;

    public static void withMoney(double amount) throws MinBalanceException {
        if(currentBalance <= amount)
        {
            throw  new MinBalanceException(amount);
        }
        currentBalance-=amount;
        System.out.println(currentBalance+" :after withdraw");
    }
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount to withdraw");
        double amount = sc.nextDouble();
        try{
            withMoney(amount);
        }
        catch (MinBalanceException e)
        {
            System.out.println(e);
        }
    }
}

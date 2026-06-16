package multiThreading.synchronization;

class ATMmachine{
   synchronized public void checkBlanace(String name)
    {
        System.out.print(name+" is checking");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("balance");
    }
    synchronized public void withDrawBalance(String name,int amount)
    {
        System.out.print(name+" is withdrawing "+amount);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(" rupes");

    }
}

class Customer1 extends Thread{
    ATMmachine atMmachine;
    Customer1(ATMmachine atMmachine)
    {
        this.atMmachine = atMmachine;
    }

    public void run()
    {
        atMmachine.checkBlanace("Bhanuprakash");
        atMmachine.withDrawBalance("Bhanuprakash",100);
    }

}
class Customer2 extends Thread{
    ATMmachine atMmachine;
    Customer2(ATMmachine atMmachine)
    {
        this.atMmachine = atMmachine;
    }

    public void run()
    {
        atMmachine.checkBlanace("Rakesh");
        atMmachine.withDrawBalance("Rakesh",100);
    }

}

public class StudentChalangeATMmachine {
    public static void main(String[] args) {
        ATMmachine atMmachine = new ATMmachine();
        Customer1 customer1 = new Customer1(atMmachine);
        Customer2 customer2 = new Customer2(atMmachine);
        customer1.start();
        customer2.start();
    }
}

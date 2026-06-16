package multiThreading.synchronization.interThreadCommunication;


import java.util.HashSet;

class SharedObject{
    private int value =0;
    boolean flag = true;
    synchronized public int getValue() {
        int x =0;

        while(flag) {
            System.out.println(flag+" :flag");
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        x = value;
        flag = true;
        notify();
        return x;
    }

    synchronized public void setValue(int value) {
        while(!flag)
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        this.value = value;
        flag = false;
        notify();
    }
}
class Producers extends Thread{
    SharedObject sharedObject;
    public Producers(SharedObject sharedObject)
    {
        this.sharedObject = sharedObject;
    }
    public void run()
    {
        int i=0;
        while(true)
        {
            sharedObject.setValue(i);
            System.out.println("producer: "+i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            i++;
        }
    }

}

class Consumer extends Thread{
    SharedObject sharedObject;
    public Consumer(SharedObject sharedObject)
    {
        this.sharedObject = sharedObject;
    }

    public void run()
    {
        while(true)
        {
            System.out.println("consumer Consuming: "+sharedObject.getValue());
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
public class InterThreadCommunication {
    public static void main(String[] args) {

        SharedObject sharedObject = new SharedObject();
        Producers producers = new Producers(sharedObject);
        Consumer consumer = new Consumer(sharedObject);
        producers.start();
        consumer.start();
    }
}

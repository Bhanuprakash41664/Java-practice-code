package multiThreading;

public class RunnableCustomeThread implements Runnable{
    @Override
    public void run() {
        int i =0;
        while(i<=100)
        {
            System.out.println("Hi from cusumer: "+i);
            i++;
        }
    }

    public static void main(String[] args) {
        RunnableCustomeThread th = new RunnableCustomeThread();
        Thread thread = new Thread(th);
        thread.start();
        int i =0;
        while(i<=100)
        {
            System.out.println("Hi from producer: "+i);
            i++;
        }
    }
}

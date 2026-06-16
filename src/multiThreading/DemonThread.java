package multiThreading;

class DemoThreadClasses extends Thread{
    public void run ()
    {
        int i =0;
        while(true)
        {
            System.out.println(i+" :run");
            i++;
        }
    }
}
public class DemonThread {
    public static void main(String[] args) throws InterruptedException {

        DemoThreadClasses demoThreadClasses = new DemoThreadClasses();
        demoThreadClasses.setDaemon(true);
        System.out.println(demoThreadClasses.getPriority());
        demoThreadClasses.setPriority(5);
        demoThreadClasses.start();
        demoThreadClasses.join();

    }
}

package multiThreading;

class CustomThreadClass extends Thread{
    public void run ()
    {
        int i =0;
        while(true)
        {
            System.out.println(i+" :run child");
            i++;
        }
    }
}
public class YeildThreadClass {
    public static void main(String[] args) throws InterruptedException {

        CustomThreadClass customThreadClass = new CustomThreadClass();
        customThreadClass.start();
        int i =0;
        while(true)
        {
            Thread.yield();
            System.out.println(i+" :run main");
            i++;
        }

    }
}

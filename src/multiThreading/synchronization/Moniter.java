package multiThreading.synchronization;

class Mydata{
    void display(String s)
    {
        synchronized (this)
        {
            for(int i =0;i<s.length();i++)
            {

                System.out.println(s.charAt(i));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        }

    }
}

class MyMoniterThread extends Thread{
    private Mydata d;
    public MyMoniterThread(Mydata d)
    {
        this.d=d;
    }
    public void run()
    {
        d.display("Bhanu");
    }
}

class MyMoniterThread2 extends Thread {
    private Mydata d;
    public MyMoniterThread2(Mydata d)
    {
        this.d=d;
    }
    public void run()
    {
        d.display("prakash");
    }
}

public class Moniter {
    public static void main(String[] args) {

        //shared resource
        Mydata mydata = new Mydata();

        MyMoniterThread myMoniterThread = new MyMoniterThread(mydata);
        MyMoniterThread2 myMoniterThread2 = new MyMoniterThread2(mydata);

        myMoniterThread.start();
        myMoniterThread2.start();

    }
}

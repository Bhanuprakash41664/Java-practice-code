package multiThreading;

import Abstractclasses.SubParent;
 class MyThread extends Thread{
     public MyThread(String s) {
         super(s);
     }
     public void run()
     {
         int i =0;
         while(i<1000)
         {
             System.out.println(i+": Consumers");
             i++;
//             try{
//                 Thread.sleep(1000);
//             }
//             catch (InterruptedException e)
//             {
//                 System.out.println(e.getMessage());
//             }
         }

     }
}

class MyThread2 extends Thread{
     public MyThread2(String s) {
         super(s);
     }

     public void run()
     {

         int i =0;
         while(i<1000)
         {
//             try{
//                 Thread.sleep(1000);
//             }
//             catch (InterruptedException e)
//             {
//                 System.out.println(e.getMessage());
//             }
             System.out.println(MyThread.currentThread()+"prakashBhanuprakash");

             System.out.println(i+": producers");
             i++;
         }
     }
}

public class CustomThread {

    public static void main(String[] args)  {
        MyThread myThread = new MyThread("Bhanuprakash");
        MyThread2 myThread2 = new MyThread2("Thread2Method");
//        System.out.println( myThread.getThreadGroup());
//        System.out.println(myThread.getClass());
//        System.out.println(myThread.getPriority());
//        System.out.println(myThread.getContextClassLoader());
//        System.out.println(myThread.getId());
//        System.out.println(myThread.getName());
//        System.out.println(myThread.getStackTrace());
//        myThread.start();
//        System.out.println(myThread.getState());
//        System.out.println(myThread.getUncaughtExceptionHandler());

        myThread.setDaemon(true);
        myThread.start();
        myThread2.setPriority(1);
        myThread2.start();
    }
}

package multiThreading;

class StudentThread extends Thread{
    public void run()
    {
        int i =0;
        while(i <=1000)
        {
            System.out.println(i+". "+"Hello from student");
            i++;
        }
    }

}

public class MultithreadingCustom {
    public static void main(String[] args) {
        StudentThread studentThread = new StudentThread();
        studentThread.start();

        int J =0;
        while(J<=100)
        {
            System.out.println(J+". "+"Hii from Teacher");
            J++;
        }

    }
}

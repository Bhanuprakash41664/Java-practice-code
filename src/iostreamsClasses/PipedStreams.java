package iostreamsClasses;

import java.io.*;

class Producers extends Thread{
    OutputStream os;
    public Producers(OutputStream o)
    {
        os=o;
    }

    public void run()
    {
        int count =1;
        while(true)
        {

            try {
                os.write(count);
                System.out.println("Producers: "+count);
                count++;
                Thread.sleep(100);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }

}

class Consumers extends Thread{
    InputStream is;
    public Consumers(InputStream i)
    {
        is=i;
    }

    public void run()
    {
        int x;
        while(true)
        {

            try {
                x = is.read();
                System.out.println("Consumers: "+x);
                Thread.sleep(100);
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }

}

public class PipedStreams {
    public static void main(String[] args) throws IOException {
        PipedInputStream pipedInputStream = new PipedInputStream();
        PipedOutputStream pipedOutputStream = new PipedOutputStream();

        pipedInputStream.connect(pipedOutputStream);

        Producers producers = new Producers(pipedOutputStream);
        Consumers consumers = new Consumers(pipedInputStream);
        producers.start();
        consumers.start();


    }
}

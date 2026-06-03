package interfaces.phoneExample;

public class Smartphone extends Phone implements Icamera,Imusicplayer{

    public void videoCall()
    {
        System.out.println("Video call is on");
    }
    @Override
    public void click() {
        System.out.println("Camera Is Clicked");

    }

    @Override
    public void record() {
        System.out.println("Camera is recorded");

    }

    @Override
    public void play() {
        System.out.println("Camera is played");

    }

    @Override
    public void pause() {
        System.out.println("Camera is paused");

    }

    @Override
    public void stop() {
        System.out.println("Camera is stoped");

    }

    public static  void main (String[] args)
    {
        System.out.println("this is the mainmethod");
    }
}

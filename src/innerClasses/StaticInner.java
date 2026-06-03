package innerClasses;

class Souter{
    int x = 10;
    static int y =20;
    static class Sinner{
        public void display()
        {
            System.out.println(y);
        }
    }
}

public class StaticInner {
    public static void main(String[] args) {
        Souter.Sinner o = new Souter.Sinner();
        o.display();

    }
}

package staticClasses;

class HondaCity{
    int x =10;
    static int y =20;
    public void show()
    {
        System.out.println(x+ " "+y);
    }
    public static void display()
    {
        System.out.println(y);
    }
}

public class StaticTest {
    public static void main(String[] args) {
        HondaCity hondaCity = new HondaCity();
        HondaCity hondaCity1 = new HondaCity();
        hondaCity.x=20;
        HondaCity.y=100;
        hondaCity.show();
        hondaCity1.show();

    }
}

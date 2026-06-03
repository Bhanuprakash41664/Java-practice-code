package studentChalangeAbstract;

public class Circle extends Shape{
    int radius;

    public Circle(int radius)
    {
        this.radius = radius;
    }
    @Override
    public double peremeter() {

        return 2*3.14*radius;
    }
    @Override
    public double area() {
        return 3.14*radius*radius;
    }
}

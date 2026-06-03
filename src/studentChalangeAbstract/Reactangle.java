package studentChalangeAbstract;

public class Reactangle extends Shape{

    int length;
    int breadth;

    public Reactangle (int length,int breadth)
    {
        this.length = length;
        this.breadth = breadth;
    }
    @Override
    public double peremeter() {
        return 2*(length+breadth);
    }

    @Override
    public double area() {
        return length*breadth;
    }
}

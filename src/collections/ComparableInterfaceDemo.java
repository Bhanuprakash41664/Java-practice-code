package collections;

import java.util.TreeSet;

class Point implements Comparable{
    int x;
    int y;

    public Point(int x, int y) {
        this.y = y;
        this.x = x;
    }

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    @Override
    public int compareTo(Object o) {
        Point p = (Point) o;
        if(this.x < p.x)
        {
            return -1;
        }
        else if(this.x > p.x)
        {
            return 1;
        }
        else{
            if(this.y<p.y)
            {
                return -1;
            }
            else if(this.y > p.y)
            {
                return 1;
            }
            else{
                return 0;
            }
        }
    }
}

public class ComparableInterfaceDemo {
    public static void main(String[] args) {
        TreeSet<Point> points = new TreeSet<>();
        points.add(new Point(1,1));
        points.add(new Point(5,5));
        points.add(new Point(5,2));

        System.out.println(points);





    }

}

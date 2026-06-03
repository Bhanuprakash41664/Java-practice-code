package innerClasses;

class Outer{
    int x=10;
    public void display()
    {
        class Inner{
            int y=20;
            public void innerDisplay(){
                System.out.println("displaying innerClassDisplay: "+y);
            }
        }
        Inner inner = new Inner();
        inner.innerDisplay();
    }
}

public class LocalInnerClass {

    public static void main(String[] args) {
        Outer outer = new Outer();
        outer.display();
    }
}

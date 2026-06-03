package innerClasses;
class OuterClass{
    int x =10;
    class InnerClass{
        int y=20;
        public void printInnerDisplay()
        {
            System.out.println(x+" "+y);
        }
    }
    public void printOuterDisplay()
    {
        InnerClass innerClass = new InnerClass();
        innerClass.printInnerDisplay();
        System.out.println(innerClass.y);
    }
}

public class NestedInnerClass {
    public static void main(String[] args) {
        OuterClass.InnerClass oi = new OuterClass().new InnerClass();
        oi.printInnerDisplay();
    }
}

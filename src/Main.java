import Abstractclasses.SubParent;
import Abstractclasses.SuperParent;
import interfaces.Test;
import interfaces.Test2;
import interfaces.phoneExample.Icamera;
import interfaces.phoneExample.Imusicplayer;
import interfaces.phoneExample.Phone;
import interfaces.phoneExample.Smartphone;
import studentChalangeAbstract.Circle;
import studentChalangeAbstract.Reactangle;


class Parent {
    public  Parent() {
        System.out.println("Parent method is called");
    }

    public static  void display()
    {
        System.out.println("Bhanupraash");
    }
}
class Child extends Parent{
    public Child ()
    {
        System.out.println("Child constructor is called");
    }
}
public class Main {
    public static void main(String[] args) {

        Parent.display();
//        Child child = new Child();
//        SuperParent superParent = new SuperParent();
        SubParent subParent = new SubParent();
        subParent.meth2();

        //StudentChalageAbstract classes

        Reactangle reactangle = new Reactangle(2,4);
        System.out.println("Permeter of the reactange: "+reactangle.peremeter());
        System.out.println("Area of the reactange: "+reactangle.area());

        Circle circle = new Circle(5);
        System.out.println("Parementer of the Cirlcle: "+circle.peremeter());
        System.out.println("area of the Cirlcle: "+circle.area());

        //Interfaces

        Test test = new Test2();
        test.meth1();
        test.meth2();

        Test2 test2 = new Test2();
        test2.meth3();



        //Intefaces smartphone Example

        Smartphone s = new Smartphone();
        Phone p = s;
        Icamera c = s;
        Imusicplayer m = s;
    }
}
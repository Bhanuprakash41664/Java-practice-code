package constructorClasses;

import interfaces.Test2;

class parentConstructor{
    String name ;
//    public parentConstructor(String name)
//    {
//        System.out.println("ParentConstructor is called"+name);
//    }
}

public class constructorClass extends parentConstructor {
    public constructorClass(String name)
    {

        this("bhanu","lagishetty");
//        super(name);
        System.out.println("ChildConstructorIsCalled");
    }
    public constructorClass(String name,String surname)
    {
//        super(name);
        System.out.println("two parameterized constructor is called"+name+surname);
    }


    public static void main(String[] args) {
        constructorClass constructorClass = new constructorClass("Bhanu");
    }

}

package constructorClasses;

class parentConstructor{
    String name ;
    public parentConstructor(String name)
    {
        System.out.println("ParentConstructor is called"+name);
    }
}

public class constructorClass extends parentConstructor {
    public constructorClass(String name)
    {
        super(name);
        System.out.println("ChildConstructorIsCalled");
    }

    public static void main(String[] args) {
        constructorClass constructorClass = new constructorClass("Bhanu");

    }

}

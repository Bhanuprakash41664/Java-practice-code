package accessmodifiers.myAccessModifilers;

public class DemoTest2 {
    DemoTest demoTest = new DemoTest();

    public void show()
    {
        System.out.println(demoTest.x);
        System.out.println(demoTest.u);
        System.out.println(demoTest.z);
//        System.out.println(demoTest.y);
    }

    public static void main(String[] args) {
    }

}

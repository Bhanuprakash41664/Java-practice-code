package WrapperClasses;

public class WrapperDemo {
    public static void main(String[] args) {
        Integer i = 10; // boxing
        Integer i1 = Integer.valueOf("1010");
        System.out.println(i.toString());

        int prasevalue = Integer.parseInt("837kjshdf");
        System.out.println(prasevalue);

        Float f1 = 14.6f;
        Float f2 = Float.valueOf("14.6");

        int a = i.intValue();
        System.out.println(i);
        int b2 = i;
        System.out.println(b2);


        System.out.println(f2);






        Byte b =15;
        System.out.println(i);

        int value = i.intValue();  //unboxing
        int value2 = i ; // autounboxing
        int value3 = Integer.parseInt("1234");
        System.out.println(value3+": valueThree");
        System.out.println(Integer.reverse(1234));
        System.out.println(Integer.reverseBytes(1234));
        System.out.println(Integer.sum(10,20));


    }
}

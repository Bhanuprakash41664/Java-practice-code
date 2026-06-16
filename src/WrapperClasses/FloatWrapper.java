package WrapperClasses;

public class FloatWrapper {
    public static void main(String[] args) {
        float a = 12.5f;
        Float b = -Float.valueOf("12.5")/0;
//        System.out.println(b.equals(a));
        System.out.println(b.isInfinite());
        System.out.println(b == Float.POSITIVE_INFINITY);
        System.out.println(b == Float.NEGATIVE_INFINITY);

        Float c = (float) Math.sqrt(-1);
        System.out.println(c+ " "+c.isNaN());


        Character ch = 'A';
        System.out.println(Character.isLetter('A'));

        Boolean b1 = Boolean.valueOf("true");

    }
}

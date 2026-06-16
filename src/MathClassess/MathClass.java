package MathClassess;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

public class MathClass {
    public static void main(String[] args) {
        System.out.println(Math.abs(-124));
        System.out.println(StrictMath.abs(125));
        System.out.println((int)Math.cbrt(125));
        System.out.println(Math.decrementExact(2));
        System.out.println(Math.getExponent(12.345));
        System.out.println(Math.floorDiv(15,1));
        System.out.println((int)Math.ceil(Math.random()*10));
        System.out.println(Math.pow(2,3));
        System.out.println(Math.nextAfter(12,11));

    }
}

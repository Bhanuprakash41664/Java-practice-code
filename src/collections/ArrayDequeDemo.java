package collections;

import java.util.ArrayDeque;

public class ArrayDequeDemo {
    public static void main(String[] args) {
        ArrayDeque<Integer> a = new ArrayDeque<>();
        a.offerLast(10);
        a.offerLast(20);
        a.offerLast(30);
        a.offerLast(40);
        a.pollLast();
        a.remove(20);
        System.out.println(a);
//        a.offerFirst(1);
//        a.offerFirst(2);
//        a.offerFirst(3);
//        a.offerFirst(4);
//        System.out.println(a);
    }

}

package collections;

import java.util.List;
import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Integer> t = new TreeSet<>();
        t.add(10);
        t.addAll(List.of(20,30,40,50));
        System.out.println(t);

        TreeSet<Integer> t2= new TreeSet<>((a,b)->b-a);
        t2.addAll(List.of(10,20,30,40));
        System.out.println(t2);

        TreeSet<Integer> t3 = new TreeSet<>(t2);
        System.out.println(t3);
    }
}

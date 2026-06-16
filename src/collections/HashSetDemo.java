package collections;

import java.util.HashSet;
import java.util.List;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<Integer> h = new HashSet<>(20,0.25f);
        h.add(10);
        h.add(20);
        h.addAll(List.of(10,20,30,40));
        System.out.println(h);

    }
}

package collections;

import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        l1.add(10);
        l1.add(20);
        l1.add(30);
        l1.add(40);
        LinkedList<Integer> l2 = new LinkedList<>(List.of(100,120));
        System.out.println(l1);
        l1.addAll(l2);
        System.out.println(l1);
        l1.addFirst(60);
        l1.addLast(1000);
        System.out.println(l1);
        l1.remove();
        System.out.println(l1);
        l1.removeLast();
        System.out.println(l1);
    }
}

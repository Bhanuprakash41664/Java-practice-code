package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class CollectionClasses {
    public static void main(String[] args) {
        ArrayList<Integer> a1 = new ArrayList<>(20);
        ArrayList<Integer> a2 = new ArrayList<>(List.of(50,40,30));

        a1.add(10);
        a1.add(20);
        System.out.println(a1);
//        a1.addAll(a2);
        a1.addAll(1,a2);
        System.out.println(a1);
        System.out.println(a1.contains(50));
        System.out.println(a1.get(4));
        System.out.println(a1.indexOf(30));
        System.out.println(a1.lastIndexOf(30));
        a1.retainAll(a2);
        a1.replaceAll(el->el*2);
        System.out.println(a1);
        a1.set(2,90);
        System.out.println(a1);
        a1.add(16);
        a1.add(17);
        Iterator<Integer> it = a1.iterator();
        while(it.hasNext())
        {
            System.out.print(it.next()+" ");
        }

        System.out.println();
        ListIterator<Integer> it2 = a1.listIterator(a1.size());
        while(it2.hasPrevious())
        {
            System.out.print(it2.previous()+" ");
        }

        a1.forEach(System.out::println);



    }
}

package collections;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class MyCompare implements Comparator<Integer> {

    @Override
    public int compare(Integer o1, Integer o2) {
        if(o1>o2) return -1;
        if(o1<o2) return 1;
        return 0;
    }


}

public class PriorityQueueDemo {
    public static void main(String[] args) {
        MyCompare myCompare = new MyCompare();
//        PriorityQueue<Integer> p = new PriorityQueue<>(myCompare);
        PriorityQueue<Integer> p = new PriorityQueue<>((a,b)->b-a);
        p.add(10);
        p.add(8);
        p.add(90);
        p.add(-1);
        System.out.println(p.peek());
        p.remove(10);
        System.out.println(p);
        System.out.println(p.comparator());


    }
}

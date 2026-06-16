package collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer,String> h = new HashMap<>(Map.of(10,"prakash",12,"ashok",13,"jeevan"));
        h.put(10,"Bhanu");
        h.put(5,"Bhanu");
        System.out.println(h);

       Set<Map.Entry<Integer,String>> h2 = h.entrySet();

       for(Map.Entry<Integer,String> entry:h2)
       {
           System.out.println(entry.getKey()+" : "+entry.getValue());
       }
        System.out.println(h2);

        TreeMap<Integer,String> t = new TreeMap<>((a,b)->b-a);
        t.putAll(Map.of(1,"prakash",5,"ashok",3,"jeevan"));
        t.firstEntry();
        System.out.println(t.floorEntry(2));
        System.out.println(t.ceilingEntry(9));
        System.out.println(t);


    }
}

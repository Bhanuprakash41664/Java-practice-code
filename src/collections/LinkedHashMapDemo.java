package collections;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<Integer,String> h = new LinkedHashMap<>(5,0.75f,true)
        {
            protected boolean removeEldestEntry(Map.Entry e)
            {
                return size()>5;
            }
        };
        h.put(1,"Bhanu");
        h.put(2,"prakash");
        h.put(3,"lagishetty");
        h.put(4,"ashok");
        h.put(5,"jeevan");
        System.out.println(h.get(1));
        h.put(6,"variable");
        System.out.println(h);
        System.out.println(h);
    }
}

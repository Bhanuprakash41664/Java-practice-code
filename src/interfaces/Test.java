package interfaces;

import java.util.concurrent.ConcurrentHashMap;

public interface Test {
    void meth1 ();
    void meth2 ();

    public static void main(String[] args) {
        ConcurrentHashMap<Integer,String> h = new ConcurrentHashMap<>();
        h.put(10,"Bhanuprakash");
    }

}

package steams;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParallelSteams {
    public static void main(String[] args) {
        int size = 10_000;
        List<Integer> a = new ArrayList<>(100000);
        Random random = new Random();
        for(int i =1;i<size;i++)
        {
            a.add(random.nextInt(100));
        }
        System.out.println(a);
        System.out.println(a.size());
        long timestart = System.currentTimeMillis();

        int sum2 = a.stream()
                .map(i->i*2)
                .mapToInt(i->i).sum();

        long timeEnd = System.currentTimeMillis();

        long timestart2 = System.currentTimeMillis();



        int sum3 = a.parallelStream()
                        .map(i->i*2)
                                .mapToInt(i->i).sum();
        long time2end = System.currentTimeMillis();

        System.out.println(sum2+" "+sum3);
        System.out.println("First TIME; "+(timeEnd-timestart));
        System.out.println("Second TIME; "+(time2end-timestart2));



    }
}

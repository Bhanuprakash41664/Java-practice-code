package steams;

import java.util.ArrayList;
import java.util.List;
import java.lang.String;
import java.util.Optional;

public class OptionalClass {
    public static void main(String[] args) {
        List<String> l1 = new ArrayList<>(List.of("Hanukkahs","Laxmi","prasad","kumar"));
        List<String>l3 = l1.stream().filter(i->i.contains("x")).toList();
        Optional<String> name  = l1.stream().filter(i->i.contains("x")).findFirst();
        System.out.println(name.get());


    }
}

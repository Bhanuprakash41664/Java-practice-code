package singletonClasses.studentChalange;

public class Student {

        public static void main(String[] args) {

            String s = "Bhanu";
            System.out.println(s.hashCode());
            s ="Bhanu";
            System.out.println(s.hashCode());
            System.out.println(s.hashCode());
        }

}

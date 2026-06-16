package iostreamsClasses;

import java.io.*;

public class ObjectStreamDemo {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        FileOutputStream fileOutputStream = new FileOutputStream("src/iostreamsClasses/text.txt");
        FileInputStream fileInputStream = new FileInputStream("src/iostreamsClasses/text.txt");

        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
        Student student = new Student();
        student.rollNo = 104;
        student.name = "Ashok";
        student.dep ="ECE";

        Integer s = (int)0.6;

        objectOutputStream.writeObject(student);

        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        Student student1 ;
        student1 = (Student) objectInputStream.readObject();
        System.out.println(student1.rollNo);
        System.out.println(student1.name);
        System.out.println(student1.dep);
    }

}

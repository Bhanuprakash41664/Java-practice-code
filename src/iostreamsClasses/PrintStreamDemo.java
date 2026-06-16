package iostreamsClasses;

import java.io.*;

class Student implements Serializable{
    int rollNo;
    String name;
    String dep;
}

public class PrintStreamDemo {
    public static void main(String[] args) throws Exception {
        Student student = new Student();
        FileOutputStream fileOutputStream = new FileOutputStream("src/iostreamsClasses/text.txt");
        PrintStream printStream = new PrintStream(fileOutputStream);
        student.name ="prakash";
        student.rollNo = 99;
        student.dep ="ECE";
//        printStream.println(student.name);
//        printStream.println(student.rollNo);
//        printStream.println(student.dep);

//        FileInputStream fileInputStream = new FileInputStream("src/iostreamsClasses/text.txt");
//        InputStreamReader isr = new InputStreamReader(fileInputStream);
//        BufferedReader bufferReader = new BufferedReader(isr);
//        Student student1 = new Student();
//
//        student1.name = bufferReader.readLine();
//        System.out.println(student1.name);
//        student1.rollNo = Integer.parseInt(bufferReader.readLine());
//        System.out.println(student1.rollNo+ " :rollNo");
//        student1.dep=bufferReader.readLine();
//        System.out.println(student1.dep);


        //Data streams

        DataOutputStream d = new DataOutputStream (fileOutputStream);
        d.writeInt(student.rollNo);
        d.writeUTF(student.name);
        d.writeUTF(student.dep);
        d.flush();

        FileInputStream fs = new FileInputStream("src/iostreamsClasses/text.txt");
        DataInputStream dI = new DataInputStream(fs);
        Student student1 = new Student();
        student1.rollNo = dI.readInt();
        student1.name = dI.readUTF();
        student1.dep = dI.readUTF();
        System.out.println(student1.rollNo);
        System.out.println(student1.name);
        System.out.println(student1.dep);
        System.out.println();

    }
}

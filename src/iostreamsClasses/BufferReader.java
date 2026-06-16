package iostreamsClasses;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;

public class BufferReader {
    public static void main(String[] args) throws Exception {
        FileReader fi = new FileReader("src/iostreamsClasses/text.txt");
        BufferedReader bis = new BufferedReader(fi);
        System.out.println(fi.markSupported());
        System.out.println(bis.markSupported());

        System.out.println(bis.read());
        System.out.println(bis.read());
        System.out.println(bis.read());
        System.out.println(bis.read());
        bis.mark(2);
        System.out.println(bis.read());
        System.out.println(bis.read());
        System.out.println(bis.read());
        System.out.println(bis.read());
        bis.reset();
        System.out.println((char)bis.read());
        System.out.println((char)bis.read());

    }

}

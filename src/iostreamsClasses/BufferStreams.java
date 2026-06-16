package iostreamsClasses;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class BufferStreams {
    public static void main(String[] args) throws Exception {
        FileInputStream fi = new FileInputStream("src/iostreamsClasses/text.txt");
        BufferedInputStream bis = new BufferedInputStream(fi);
        System.out.println(fi.markSupported());
        System.out.println(bis.markSupported());
//        bis.mark(1);  // allows up to 1000 bytes before bookmark expires

//        int x;
//        while((x =bis.read())!=-1)
//        {
//            System.out.print((char) x);
//        }

        System.out.println("readding -----------------");

        System.out.println((char)bis.read());
        System.out.println((char)bis.read());
        System.out.println((char)bis.read());
        System.out.println((char)bis.read());
        bis.mark(2);
        System.out.println((char)bis.read());
        System.out.println((char)bis.read());
        System.out.println((char)bis.read());
        System.out.println((char)bis.read());
        bis.reset();
        System.out.println((char)bis.read());
        System.out.println((char)bis.read());

    }

}

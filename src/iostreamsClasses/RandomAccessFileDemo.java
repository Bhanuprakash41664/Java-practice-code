package iostreamsClasses;

import java.io.FileNotFoundException;
import java.io.RandomAccessFile;

public class RandomAccessFileDemo {
    public static void main(String[] args) throws Exception {
        RandomAccessFile randomAccessFile = new RandomAccessFile("src/iostreamsClasses/text.txt","rw");
        System.out.println((char)randomAccessFile.read());
        System.out.println((char)randomAccessFile.read());
        System.out.println((char)randomAccessFile.read());
        randomAccessFile.write('A');
        System.out.println((char)randomAccessFile.read());
        randomAccessFile.skipBytes(3);
        System.out.println((char)randomAccessFile.read());
        randomAccessFile.seek(3);
        System.out.println((char)randomAccessFile.read());
        System.out.println(randomAccessFile.getFilePointer());
    }
}

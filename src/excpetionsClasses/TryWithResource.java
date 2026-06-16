package excpetionsClasses;


import java.io.FileInputStream;
import java.io.IOException;

public class TryWithResource {
    public static void handleFileMethod() throws IOException {
        FileInputStream f = null;
        try{
            f = new FileInputStream("text.txt");
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
        finally {
            if(f!=null)
            {
                try{
                    f.close();
                } catch (IOException e) {
                    throw new IOException(e);
                }
            }
        }
    }
    public void handleFileMethodWithResource()
    {
        try(FileInputStream f = new FileInputStream("Text.txt")){
            System.out.println("FileerStream");
        }
        catch (IOException e)
        {
            System.out.println(e);
        }
    }
    public static void main(String[] args) {

    }
}

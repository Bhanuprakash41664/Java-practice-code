package excpetionsClasses;

class StackOverflowException extends Exception{
   public String toString()
   {
        return "Statckover flow exeception is occured";
   }
}
class StackUnderflowException extends Exception{
    public String toString()
    {
        return "StarckUnder flow exception is occured";
    }
}
public class StudentChallangeException {
    private int size;
    private int top = -1;
    private int s[];
    public StudentChallangeException(int size){
        this.size = size;
        s = new int[size];
    }
    public void push(int x) throws StackOverflowException {
        if(top == size -1)
        {
            throw new StackOverflowException();
        }
        s[++top] = x;
    }
    public int pop() throws StackUnderflowException {
        if(top == -1)
        {
            throw new StackUnderflowException();
        }
        int x = s[top];
        top--;
        return x;
    }

    public static void main(String[] args) throws StackUnderflowException, StackOverflowException {
        StudentChallangeException a = new StudentChallangeException(4);
        try{
            a.push(10);
            a.push(20);
            a.push(20);
            a.push(40);
            a.push(80);

        }
        catch (StackOverflowException e)
        {
            System.out.println(e);
        }

        System.out.println("Bhanuprakash");



    }
}

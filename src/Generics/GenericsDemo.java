package Generics;

import java.sql.SQLOutput;

@SuppressWarnings("unchecked")
class GenericClass<T extends Number> {
    int length =0;
    T data[] = (T[]) new Number[10];
    public void append(T ele)
    {
        data[length++] = ele;
    }
    public void display()
    {
        for(int i=0;i<length;i++)
        {
            System.out.println(data[i]);
        }
    }
}

class GenericSubClass<T extends Number> extends GenericClass<T>{

}

public class GenericsDemo {

    public static <E> void show(E[] list)
    {
        for(E x:list)
        {
            System.out.println(x);
        }
    }
    public static void fun(GenericClass<?> obj)
    {
        obj.display();
    }
    public static void main(String[] args) {
        GenericClass<Integer> string = new GenericClass<>();
        GenericSubClass<Integer> s = new GenericSubClass<>();
        s.append(30);
        s.append(90);
        string.append(1);
        string.append(2);
        string.append(3);
        string.append(4);
        string.display();
        //static methods
        show(new String[]{"Bhanuprakash","Lagishetty"});
        fun(string);

    }
}

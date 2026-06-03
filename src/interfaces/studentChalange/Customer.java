package interfaces.studentChalange;

public class Customer implements Member {
    String name ;
    public Customer(String name)
    {
        this.name = name;
    }
    @Override
    public void callback() {
        System.out.println("sure I will definatly visit the store by : "+name);
    }
}

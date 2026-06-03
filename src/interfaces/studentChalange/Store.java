package interfaces.studentChalange;

public class Store {
    int count=0;
    Member mem[] = new Member[100];
    public void register(Member m)
    {
        mem[count++]= m;
    }
    public void inviteAllMembers ()
    {
        for(int i=0;i<count;i++)
        {
            mem[i].callback();
        }
    }
    public static void main (String [] args)
    {
        Store store = new Store();
        Customer customer = new Customer("Bhanuprakash");
        Customer customer1 = new Customer("prakash");
        store.register(customer);
        store.register(customer1);
        store.inviteAllMembers();
    }
}

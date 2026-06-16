package ReflectionPakage;

import java.lang.reflect.Field;

class Demo{
    int value;
    int assigned;
    private int room;

    public int getRoom() {
        return room;
    }

    public void setRoom(int room) {
        this.room = room;
    }

    public Demo()
    {
        System.out.println("Constructor is called");
    }

}

public class ReflectionDemo {
    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException {

        Demo demo1 = new Demo();
        Class demo = demo1.getClass();
        Field filed = demo.getDeclaredField("room");
        filed.setAccessible(true);
        filed.set(demo1, 100);
        System.out.println(demo1.getRoom());
    }
}

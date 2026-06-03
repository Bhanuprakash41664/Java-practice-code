package innerClasses;

abstract class My{
    abstract void display();
}

class AOuterClass{
    public void outerDisplay(){
        My my = new My() {
            @Override
            void display() {
                System.out.println("Calling Ananymus function");
            }
        };
        my.display();
    }
}
public class AnonymousClass {
    public static void main(String[] args) {
        AOuterClass aOuterClass = new AOuterClass();
        aOuterClass.outerDisplay();
    }
}

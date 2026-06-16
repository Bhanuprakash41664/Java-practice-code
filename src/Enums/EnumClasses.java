package Enums;

import java.sql.SQLOutput;

enum Dept{
    CS("Bhanuprakash","BlockA"), CIVIL("Ravi","BlockB"),IT("kumar","BlockC"),MECH("sukesh","Blockd");

    private String headName;
    private String location;

    public String getLocation() {
        return location;
    }

    public String getHeadName() {
        return headName;
    }

    private Dept()
    {
        System.out.println(this.name());
    }

    Dept(String headName, String location) {
        this.headName = headName;
        this.location = location;
    }

    public void dislay()
    {
        System.out.println(this.name()+" "+this.ordinal());
    }
}

public class EnumClasses {
    public static void main(String[] args) {
        Dept dept = Dept.CS;
        dept.dislay();

        Dept List[] = Dept.values();
        System.out.println(dept.getHeadName());
        System.out.println(dept.getLocation());

//        for(Dept d: List )
//        {
//            System.out.println(d);
//        }
//
//        switch (dept)
//        {
//            case CS :
//                System.out.println("CS department is selected: ");
//                break;
//            case IT:
//                System.out.println("IT department is selected: ");
//                break;
//            case MECH:
//                System.out.println("MECH department is selected: ");
//                break;
//        }
    }
}

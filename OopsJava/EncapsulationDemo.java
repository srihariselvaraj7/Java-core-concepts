
import java.util.*;

class Main {
    private int age;
    private String name;

    public void setAge(int age){
        this.age=age;
    }
    public int getAge(){
        return age;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
}

public class EncapsulationDemo{
    
    public static void main(String args[]){
        Main m=new Main();
        m.setAge(5);
        m.setName("hari");
        System.out.println("Age: "+m.getAge());
        System.out.println("Name: "+m.getName());
    }
}

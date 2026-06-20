
/*if we change a static value,it will change for all object.
it is fully class specified.not on object*/

class Worker{
    int salary=0;
    static String owner="Ratan Tata";
}
public class staticDemo {
    public static void main(String[] args) {
        Worker emp1=new Worker();
        emp1.salary=50000;
        System.out.println(Worker.owner);
        System.out.println(emp1.salary);


        Worker emp2=new Worker();
        emp2.salary=40000;
        System.out.println(emp2.salary);

        Worker.owner="Musk";
        System.out.println(Worker.owner);
    }
}

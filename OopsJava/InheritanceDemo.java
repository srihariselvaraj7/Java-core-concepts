
public class InheritanceDemo {
   protected void vehicle(){
       System.out.println("Porche");
   }
}

class car extends InheritanceDemo{
//    public static void main(String args[]){
//        car c= new car();
//        c.vehicle();
//    }

    protected void bike(){
        System.out.println("Royal Enfield");
    }
}

class model extends car{
    public static void main(String args[]){
        model m=new model();
        m.bike();
        m.vehicle();
    }
}
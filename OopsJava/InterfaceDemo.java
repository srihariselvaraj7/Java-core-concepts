
/* interface is more like abstraction.but all variables are inside interface are static and final.
   so we don't change the value once it is created.
*/

interface Forest{
    int c=10;
    void trees();
}

interface TreeHouse extends Forest{

}
class Mountains implements Forest{
    public void trees(){
        System.out.println("Mountains have large and tall trees");
    }


}

class Himalayas implements Forest{

    public void trees(){
        System.out.println("Himalayas have ice more than trees");
    }

    void ice(){
        System.out.println("Himalayas are very cold");
    }
}


public class InterfaceDemo {
    public static void main(String[] args) {
        Mountains mount=new Mountains();
        mount.trees();
        //System.out.println(Forest.c);

        Himalayas him=new Himalayas();
        him.trees();
        him.ice();

    }
}

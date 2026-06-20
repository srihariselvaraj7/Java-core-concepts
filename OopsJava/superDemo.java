
/* Super keyword used to access the parent constructor or
 function before its constructor or function
 */

class GrandFather{
    GrandFather(String name){
        System.out.println(name);
    }
    String dialouge(){
        return "Leo Das is a badass";
    }
}

class Father extends GrandFather{
    Father(String name){
        super("Antony Das"); //access the grandfather name
        System.out.println(super.dialouge()); //access the grandfather dialouge
        System.out.println(name);
    }
    String dialouge(){
        return "Na than da Leo";
    }
}

class LeoSon extends Father{
    LeoSon(){
        super("Leo Das"); //access the father name
        System.out.println(super.dialouge()); //access the father dialouge
    }
}

public class superDemo {
    public static void main(String args[]){
        LeoSon leo=new LeoSon();
    }
}

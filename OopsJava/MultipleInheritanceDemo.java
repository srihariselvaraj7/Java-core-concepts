
/* we can achieve multiple inheritance by interface*/

interface Printable{
    int a=10;
    void display();
}

interface Showable{
    void show();
}

class Document implements Printable,Showable{
    public void display(){
        System.out.println("Multiple Inheritance printed by interface");
    }
    public void show(){
        System.out.println("Multiple Inheritance showed by interface");
    }
}
public class MultipleInheritanceDemo {
    public static void main(String args[]){
        Document doc=new Document();
        doc.display();
        doc.show();
    }
}

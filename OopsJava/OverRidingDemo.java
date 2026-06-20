
class Cars{
    String name;
    double price;

    void specifications(){
        System.out.println("Cars are safe to ride");
    }
}

class Porche extends Cars{
    void specifications(){
        System.out.println("Porche is the one of luxury car");
    }
}

class Nano extends Cars{

}

public class OverRidingDemo {
    public static void main(String[] args) {
        Nano nano=new Nano();
        System.out.println(nano.name="Tata");
        System.out.println(nano.price=150000.00);
        nano.specifications();

        Porche porche=new Porche();
        System.out.println(porche.name="Speedy");
        System.out.println(porche.price=20000000.00);
        porche.specifications();
    }
}

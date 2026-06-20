
public class override {
    public static void main(String[] args) {
        indigo in=new indigo();
        in.speed();
        aeroplane ae=new aeroplane();
        ae.speed();
    }
}
class aeroplane{
    void speed(){
        System.out.println("More Speed");
    }
}

class indigo extends car{
    void speed(){
        System.out.println("Less speed");
    }
}

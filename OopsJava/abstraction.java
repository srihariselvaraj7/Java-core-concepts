public class abstraction {
    public static void main(String[] args) {
        B a=new B();
        a.hotel();
    }
}

abstract class A{
    abstract void hotel();
}

 class B extends A{
    void hotel(){

    }
}
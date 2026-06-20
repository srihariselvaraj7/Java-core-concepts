
/*you can only give abstract function inside abstract class.
abstract function does not contains any body or contents.
if you extend abstract class in another class, then you compulsory use abstract function in it.*/

abstract class Food{
    int a=10;
    abstract void Hotel();

    void Taste(){
        System.out.println("Taste is Good");
    }
}

class Biryani extends Food{

    void Hotel(){
        System.out.println("I ordered Biryani from Thalappakatti");
    }
}

class Parotta extends Food{

    void Hotel(){
        System.out.println("I ordered Parotta from Taj");
    }
    void Taste(){
        System.out.println("Taste is Bad");
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        Biryani br=new Biryani();
        br.Taste();
        br.Hotel();
        br.a=30;
        System.out.println(br.a);

        Parotta pr=new Parotta();
        pr.Hotel();
        pr.Taste();

    }
}



/* constructors used for initialize the values when object is created
this key word is used because to eliminate the confusion between variable names.
*/

public class constructorDemo {
    String name;
    String place;
    int age;

    constructorDemo(String name,String place,int age){
        this.name=name;
        this.place=place;
        this.age=age;
    }

    constructorDemo(String name,String place){
        this.name=name;
        this.place=place;
    }
    public static void main(String[] args) {
        constructorDemo cons = new constructorDemo("hari","erode",40);
        constructorDemo constructor = new constructorDemo("maddy","UK");
        System.out.println(constructor.place);
        System.out.println(cons.place);

    }
}

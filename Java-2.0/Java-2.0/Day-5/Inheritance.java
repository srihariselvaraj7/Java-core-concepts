class Animal{      //parent

    int legs=4;

    public void walk(){
        System.out.println("The animal is walking");
    }
}

class Dog extends Animal{    //child-1

    // int legs=4;

    // public void walk(){
    //     System.out.println("The animal is walking");
    // }

    public void bark(){
        System.out.println("The dog is barking");
    }
}

// class Pomerian extends Dog{    //grandchild(multilevel)

//     // int legs=4;

//     // public void walk(){
//     //     System.out.println("The animal is walking");
//     // }

//     // public void bark(){
//     //     System.out.println("The dog is barking");
//     // }

//     String color="Black";
// }

class Elephant extends Animal{    //child-2

    // int legs=4;

    // public void walk(){
    //     System.out.println("The animal is walking");
    // }

    int trunk =2;

    public void sound(){
        System.out.println("The elephant sound is scary");
    }
}

class inheritance{
    public static void main(String[] args) {
        Dog Jimmy = new Dog();
        Jimmy.bark();
        Jimmy.walk();
        System.out.println(Jimmy.legs);


        Elephant manik = new Elephant();
        manik.sound();
        manik.walk();
        System.out.println(manik.trunk);

    }
}
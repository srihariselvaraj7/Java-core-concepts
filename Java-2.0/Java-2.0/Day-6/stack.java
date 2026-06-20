import java.util.Stack;

public class stack{
    public static void main(String args[]){
        Stack<String> animals = new Stack<>();
        animals.push("Dog");
        animals.push("Cat");
        animals.push("Lion");
        animals.push("Panda");
        animals.push("Tiger");
        animals.push("Elephant");
        System.out.println("Stack before popping "+animals);

        animals.pop();
        System.out.println("Stack after popping "+animals);
    }
}
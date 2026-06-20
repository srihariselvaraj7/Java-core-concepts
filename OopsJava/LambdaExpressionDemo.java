
/* we cannot create object for interface directly but, we create interface function inside object.
 this can also, achieved by lambda function which reduce code
 */

interface Lambda{
    void display();
}

public class LambdaExpressionDemo{
    public static void main(String[] args) {

        /*Lambda lam=new Lambda(){
            public void display(){
                System.out.println("This is Lambda function");
            }
        };
        lam.display();*/

        Lambda lam=()->{
            System.out.println("This is Lambda function");
        };
        lam.display();
    }
}

import java.util.*;
import java.util.Stack;
public class infixToPostfix{
    static int priority(char ch){
        int n=0;
        switch(ch){
            case '$':
            case '^':
                n=4;
                break;

            case '/':
            case '*':
            case '%':
                n=3;
                break;

            case '+':
            case '-':
                n=2;
                break;

            case '=':
                n=4;
                break;
        }
        return n;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        Stack<Character> Calculations = new Stack<>();
        String str=sc.nextLine();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch>='a' && ch<='z' || ch>='A' && ch<='Z' || Character.isDigit(ch)){
                System.out.print(ch+" ");
            }
            else{
                if(ch=='('){
                    Calculations.push(ch);
                }
                else if(ch==')'){
                    char a=')';
                    while(a!='('){
                        a=Calculations.pop();
                        if(a!='(' && a!=')'){
                            System.out.print(a+" ");
                        }
                    }
                }
                else{
                    int first=priority(Calculations.peek());
                    int second=priority(ch);
                    if(first<second){
                        Calculations.push(ch);
                    }
                    else{
                        System.out.print(Calculations.pop()+" ");
                        Calculations.push(ch);
                    }
                }
            }
        }
    }
}

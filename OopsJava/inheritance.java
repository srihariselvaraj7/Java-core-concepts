public class inheritance {
    public void A(){
        String s="hari";
        int num=100;
        System.out.println(s+" "+num);
    }
}

class d1 extends inheritance{
    public void B(){
        int num2=400;
        String s2="sri";
        System.out.println(s2+" "+num2);
    }
    public static void main(String args[]){
        d1 d=new d1();
        d.A();
        d.B();
    }
}

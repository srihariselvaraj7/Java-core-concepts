public class staticBlock {
    static int count=0;
     void demo1(){
        count+=1;
        int l1=10;
        int l2=10;
        System.out.println(count+l1+l2);
    }
}

class demoMethod{
    static{
        System.out.println("From static block");
    }
    public static void main(String args[]){
        staticBlock sb = new staticBlock();
        sb.demo1();
        System.out.println("count is "+staticBlock.count);
    }
}
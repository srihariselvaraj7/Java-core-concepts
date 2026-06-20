public class overload {
    public int add(int h,int s){
        int r=h-s;
        return r;
    }
    public static void main(String[] args) {
        imp i=new imp();
        System.out.println(i.add(3,4));
        System.out.println(i.add(2.2,4));
        overload ov=new overload();
        System.out.println(ov.add(3,6));
    }
}

class imp{
    public int add(int n, int s){
        int r=n+s;
        return r;
    }
    public double add(double n,int s){
        double r=n+s;
        return r;
    }
}
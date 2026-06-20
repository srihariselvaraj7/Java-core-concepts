import java.util.*;
class Arraylist{
    public static void main(String args[]){
        
        List<String> list=new ArrayList<String>();

        list.add("Erode");
        list.add("Madurai");
        list.add("Coimbatrore");
        list.add("Madurai");
        list.add("Chennai");
        list.add("Erode");

        System.out.println(list);

        Set<String> set=new HashSet(list);

        System.out.println(set);
        
    }
}
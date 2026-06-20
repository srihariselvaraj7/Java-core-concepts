import java.util.*;
public class demo33 {
    public static void main(String args[]){
        int[] n={3,4,7,2,-3,1,4,2};
        int k=7;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int c=0;
        int s=0;
        for(int i:n){
            s+=i;
            if(map.containsKey(s-k)){
                c+=map.get(s-k);
            }
            map.put(s,map.getOrDefault(s,0)+1);
        }
        System.out.println(c);
    }
}

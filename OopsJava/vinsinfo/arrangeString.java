package vinsinfo;
public class arrangeString {
    public static void main(String[] args) {
        String s="Programming";
        StringBuilder str=new StringBuilder();
        str.append(s.charAt(0));
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)!=s.charAt(i-1))
                str.append(s.charAt(i));
        }
        System.out.println(str);
    }
}

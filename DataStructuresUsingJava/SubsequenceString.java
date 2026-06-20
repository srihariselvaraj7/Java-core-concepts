/*import java.util.*;

public class SubsequenceString {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        String result=LongSub(s1,s2);
    }

    public static String LongSub(String s1, String s2){
        StringBuilder sb1=new StringBuilder();
        StringBuilder sb2=new StringBuilder();
        ArrayList<String> list=new ArrayList<>();
        Backtrack(0,s1,s2,sb1,sb2,list);
        String result="";
        for(int i=0;i<list.size();i++){
            if(result.length()<list.get(i).length())
                result=list.get(i);
        }
        return result;
    }

    public static void Backtrack(int ind, String s1, String s2, StringBuilder sb1,
                                 StringBuilder sb2, ArrayList<String> list){
        if(ind == s1.length())
            return;

        if(sb1.toString().equals(sb2.toString())){
            list.add(sb1.toString());
            return;
        }

        sb1.append(s1.charAt(ind));
        sb2.append(s2.charAt(ind));
        Backtrack(ind+1,s1,s2,sb1,sb2,list);

        sb1.deleteCharAt(sb1.length()-1);
        sb2.deleteCharAt(sb2.length()-1);
        Backtrack(ind+1,s1,s2,sb1,sb2,list);

    }
}*/

import java.util.Scanner;

public class SubsequenceString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first string:");
        String s1 = sc.nextLine();
        System.out.println("Enter the second string:");
        String s2 = sc.nextLine();

        String result = findLCS(s1, s2, 0, 0, new StringBuilder());
        System.out.println("Longest Common Subsequence: " + result);
    }

    public static String findLCS(String s1, String s2, int i, int j, StringBuilder currentLCS) {
        if (i == s1.length() || j == s2.length()) {
            // Base case: end of one string reached, return the current LCS
            return currentLCS.toString();
        }

        if (s1.charAt(i) == s2.charAt(j)) {
            // Characters match: include this character in LCS
            currentLCS.append(s1.charAt(i));
            String result = findLCS(s1, s2, i + 1, j + 1, currentLCS);
            currentLCS.deleteCharAt(currentLCS.length() - 1); // Backtrack
            return result;
        } else {
            // Characters do not match: explore both possibilities
            String skipS1 = findLCS(s1, s2, i + 1, j, currentLCS); // Skip current char of s1
            String skipS2 = findLCS(s1, s2, i, j + 1, currentLCS); // Skip current char of s2

            // Return the longer LCS between the two choices
            return skipS1.length() > skipS2.length() ? skipS1 : skipS2;
        }
    }
}


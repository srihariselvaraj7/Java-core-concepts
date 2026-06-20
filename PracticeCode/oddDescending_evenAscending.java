package PracticeCode;

import java.util.*;
public class oddDescending_evenAscending {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int srr[] = new int[n];
        int pos = 0;
        int r = n;
        int l = 1;
        while (l < r) {
            for (int i = 1; i < n; i++) {
                if (i % 2 == 0) {
                    srr[pos] = arr[i];
                } else {
                    srr[pos] = arr[n];
                }
                n--;
                pos++;
            }
        }
            for (int i = 0; i < n; i++) {
                System.out.print(srr[pos] + " ");
            }
        }
    }

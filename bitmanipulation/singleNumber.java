package bitmanipulation;

import java.util.Scanner;

public class singleNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int k=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            k=k^arr[i];
        }
        System.out.println(k);
        
        
    }
}

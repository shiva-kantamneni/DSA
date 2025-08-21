package bitmanipulation;

import java.util.ArrayList;
import java.util.Scanner;

public class noOfsubSets {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int subsets=1<<n;
        ArrayList<ArrayList<Integer>> l=new ArrayList<>();
        for(int i=0;i<subsets;i++){
            ArrayList<Integer> al=new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i&(1<<j))!=0){
                    al.add(arr[j]);
                }
            }
            l.add(al);
        }
        System.out.println(l);
    }
    
}

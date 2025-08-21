package Arrays;

import java.util.Scanner;

public class maxsubsum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter number of cons");
        int k=sc.nextInt();
        int l=0;
        int r=0;
        int maxsum=0;
        int maxLen=0;
        while(r<n){
            maxsum=maxsum+arr[r];
            if(maxsum>k){
                maxsum=maxsum-arr[l];
                l++;
            }
            if(maxsum<k){
                maxLen=Math.max(maxLen, r-l+1);

            }
            r++;
        }
    }
}

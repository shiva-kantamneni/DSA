package slidingWindow;

import java.util.Scanner;

public class maxCardsum {
    public static int maxCard(int[] arr,int k){
        int maxsum=0;
        for(int i=0;i<k;i++){
            maxsum=maxsum+arr[i];
        }
        int prevsum=maxsum;
        int l=arr.length-1;
        while(k>0){
            prevsum=prevsum-arr[k-1]+arr[l];
            maxsum=Math.max(maxsum, prevsum);
            l--;
            k--;
        }
        return maxsum;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter number of cons");
        int k=sc.nextInt();
        System.out.println(maxCard(arr, k));
        sc.close();

    }
}

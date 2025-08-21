package slidingWindow;

import java.util.Scanner;

public class consuOnes {
    public static int bruteForece(int[] arr,int k){
        int len=0;
        for(int i=0;i<arr.length;i++){
            int zeros=0;
            for(int j=i;j<arr.length;j++){
                if(arr[j]==0){
                    zeros++;
                }else if(zeros<=k){
                    len=Math.max(len, j-i+1);
                }else{
                    break;
                }
            }
        }
        return len;
    }
    public static int optimized(int[] arr,int k){
        int maxlen=0;
        int l=0,r=0;
        int c=0;
        while(r<arr.length){
            if(arr[r]==0){
                c++;
            }
            while(c>k){
                if(arr[l]==0){
                    c--;
                }
                l++;
            }
            if(c<=k){
            maxlen=Math.max(maxlen, r-l+1);
            }
        }
        return maxlen;
    }
    public static int mostOptimized(int[] arr,int k){
        int maxlen=0;
        int l=0,r=0;
        int c=0;
        while(r<arr.length){
            if(arr[r]==0){
                c++;
            }
            if(c>k){
                if(arr[l]==0){
                    c--;
                }
                l++;
            }
            if(c<=k){
                maxlen=Math.max(maxlen, r-l+1);
            }
        }
        return maxlen;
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

    }
    
}

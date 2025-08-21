import java.util.*;
public class MaxSumOfNonAdjacent {
    public static void maxSum(int[] arr,int n){
        int[] dp=new int[n+1];
        for(int i=0;i<=n;i++){
            dp[i]=-1;
        }
        System.out.println(maxSumRec(arr, n,0, dp));
    }
    public static int maxSumRec(int[] arr,int n,int ind,int[] dp){
        if(ind>n-1){
            return 0;
        }
        if(dp[ind]!=-1){
            return dp[ind];
        }
        int sum=arr[ind]+maxSumRec(arr, n, ind+2,dp);
        int nextSum=maxSumRec(arr, n, ind+1,dp);
        return dp[ind]=Math.max(sum, nextSum);
    }
    public static int max(int[] arr,int n){
        int[] dp=new int[n];
        dp[0]=arr[0];
        dp[1]=Math.max(arr[0], arr[1]);
        for(int i=2;i<n;i++){
            dp[i]=Math.max(arr[i], dp[i-2]);
        }
        return dp[n-1];

    }
        
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(max(arr, n));
    }
}

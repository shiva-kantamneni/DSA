package Arrays;
import java.util.Scanner;

public class consum {
    public static  int subArraysum(int[] arr,int n,int t)
    {
        int c=0;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++ ){
                sum=sum+arr[j];
                if(sum==t){
                    c++;
                }else if(sum>t){
                    break;
                }
            }
        }
        return c;
    }
    public static int cardSum(int[] arr,int n,int t){
        int maxsum=0;
        int lsum=0;
        for(int i=0;i<t;i++){
            lsum=lsum+arr[i];
        }
        maxsum=lsum;
        int rsum=0;
        int rindex=n-1;
        for(int i=t-1;i>=0;i--){
            lsum=lsum-arr[i];
            rsum=rsum+arr[rindex];
            rindex--;
            maxsum=Math.max(maxsum, lsum+rsum);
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
        int maxsum=0;
        int sum=0;
        // int l=0;
        // for(int i=0;i<k;i++){
        //     sum=sum+arr[i];
        // }
        // maxsum=Math.max(maxsum, sum);
        // while(k<n-1){
        //     sum=sum-arr[l];
        //     l++;
        //     sum=sum+arr[k];
        //     k++;
        //     maxsum=Math.max(maxsum, sum);
        // }
        System.out.println(maxsum);
        System.out.println(subArraysum(arr, n, 6));
        
    }
    
}

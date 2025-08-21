package stack;
import java.util.*;
public class TrappingRain {
    public static int trapping(int[] arr){
        int n=arr.length;
        int[] prefix=new int[n];
        prefix[0]=arr[0];
        for(int i=1;i<n;i++){
            if(prefix[i-1]>arr[i]){
                prefix[i]=prefix[i-1];
            }else{
                prefix[i]=arr[i];
            }
        }
        int[] suffix=new int[n];
        suffix[n-1]=arr[n-1];
        for(int i=n-2;i>=0;i--){
            if(suffix[i+1]>arr[i]){
                suffix[i]=suffix[i+1];
            }else{
                suffix[i]=arr[i];
            }
        }
        int c=0;
        for(int i=0;i<n;i++){
            int lm=prefix[i];
            int rm=suffix[i];
            if(arr[i]<lm && arr[i]<rm){
                c+=(Math.min(lm, rm)-arr[i]);
            }
        }
        return c;

    }
    public static int findOpt(int[] arr){
        int n=arr.length;
        int lmax=0,rmax=0,total=0;
        int l=0,r=n-1;
        while(l<r){
            if(arr[l]<=arr[r]){
                if(lmax>arr[l]){
                    total+=lmax-arr[l];

                }else{
                    lmax=arr[l];
                }
                l++;
            }
            else{
                if(rmax>arr[r]){
                    total+=rmax-arr[r];
                }else{
                    rmax=arr[r];
                }
                r--;
            }
        }
        return total;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println(trapping(arr));
        System.out.println(findOpt(arr));
    }
}

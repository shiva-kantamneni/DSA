import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SumSubSeq {
    public static void subSeq(int[] arr,int n,int k){
    
        List<Integer> list=new ArrayList<>();
        sumTarget(arr, n, k, 0, 0, list);

        
    }
    public static void sumTarget(int[] arr,int n,int k,int sum,int i,List<Integer> list){
        if(sum==k){
            System.out.println(list);
            
        }
        if(i>=n){
            return;
        }
     
        sum+=arr[i];
        list.add(arr[i]);
        sumTarget(arr, n, k, sum, i+1, list);
        list.remove(Integer.valueOf(arr[i]));
        sum-=arr[i];
        sumTarget(arr, n, k, sum, i+1, list);

    }
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        subSeq(arr,n,k);
    }
}


import java.util.*;

public class Subsequence {
    public static void subSeq(int[] arr){
        int n=arr.length;
        List<Integer> list=new ArrayList<>();
        subSeq(arr,n,list,0);

    }
    public static void subSeq(int[] arr,int n,List<Integer> list,int i){
        if(i>=n){
            System.out.println(list);
            return;
        }
        list.add(arr[i]);
        subSeq(arr,n,list,i+1);
        list.remove(Integer.valueOf(arr[i]));
        subSeq(arr,n,list,i+1);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        subSeq(arr);
    }
}

package stack;
import java.util.*;
public class NGE2 {
    public static void nge2(int[] arr,int n){
        int[] arr1=new int[n];
        for(int i=0;i<n;i++){
            int j=(i+1)%n;
            int flag=0;
            while(j!=i){
                if(arr[i]<arr[j]){
                    arr1[i]=arr[j];
                    flag=1;
                    break;
                }
                j=(j+1)%n;
            }
            if(flag==0){
                arr1[i]=-1;
            }
        }
        System.out.println(Arrays.toString(arr1));
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        nge2(arr, n);
        Stack<Integer> st=new Stack<>();
        int[] arr1=new int[n];
        int x=2*n-1;
        while(x>=n){
            int ind=(x)%n;
            while (!st.empty() && st.peek()<=arr[ind]) {
                st.pop();
            }
            st.add(arr[ind]);
            x--;
        }
        System.out.println(st);
        for(int i=n-1;i>=0;i--){
            while(!st.empty() && st.peek()<=arr[i]){
                st.pop();
            }
            if(st.empty()){
                arr1[i]=-1;
            }
            else{
                arr1[i]=st.peek();
            }
            st.add(arr[i]);
        }
       
        System.out.println(Arrays.toString(arr1));

    }
}

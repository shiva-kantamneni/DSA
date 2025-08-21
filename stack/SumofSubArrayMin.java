package stack;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class SumofSubArrayMin {
    public static int[] findNSE(int[] arr){
      
        int n=arr.length;
        int[] nse=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.empty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            nse[i]=st.empty()?n:st.peek();
            st.add(i);
        }
        return nse;

    }  
    public static int[] prevSE(int[] arr){
      
        int n=arr.length;
        int[] pse=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.empty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            pse[i]=st.empty()?-1:st.peek();
            st.add(i);
        }
        return pse;

    }  
    public static int sum(int[] arr){
        int[] nse=findNSE(arr);
        int []pse=prevSE(arr);
        int total=0;
        for(int i=0;i<arr.length;i++)
        {
            int left=i-pse[i];
            int right=nse[i]-i;
            total=(total+(right*left*arr[i]));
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
        System.out.println(sum(arr));

    }
}

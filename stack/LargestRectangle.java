package stack;

import java.util.Scanner;
import java.util.Stack;

public class LargestRectangle {
    public static int[] pse(int[] arr){
        int n=arr.length;
        int[] pse=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.empty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            pse[i]=st.empty()?-1:st.peek();
            st.add(i);
        }
        return pse;

    }
    public static int[] nse(int[] arr){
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
    public static int maxArea(int[] arr){
        int n=arr.length;
        int[] pse=pse(arr);
        int[] nse=nse(arr);
        int max=0;
        for(int i=0;i<n;i++){
            max=Math.max(max, arr[i]*(nse[i]-pse[i]-1));

        }
        return max;
    }
    public static int maxAreaOpt(int[] arr){
        int n=arr.length;
        int[] pse=new int[n];
        Stack<Integer> st=new Stack<>();
        int max=0;
        for(int i=0;i<n;i++){
            while(!st.empty() && arr[st.peek()]>=arr[i]){
                max=Math.max(max, arr[st.peek()]*(i-pse[st.peek()]-1));
                System.out.println(arr[st.peek()]+"   "+pse[st.peek()]+"   "+i);
                st.pop();
            }
            pse[i]=st.empty()?-1:st.peek();
            st.add(i);
        }
        return max;
    }

    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(maxArea(arr));
        System.out.println(maxAreaOpt(arr));

    }
}

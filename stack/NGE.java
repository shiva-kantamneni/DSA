package stack;

import java.util.*;

public class NGE {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

       
        Stack<Integer> st=new Stack<>();
        int[] arr1=new int[n];
        for(int i=n-1;i>=0;i--){
            if(st.empty()){
                arr1[i]=-1;
            }else{
                if(st.peek()>arr[i]){
                    arr1[i]=st.peek();
                }else{
                    while(!st.empty() && st.peek()<=arr[i]){
                        st.pop();
                    }
                    if(st.empty()){
                        arr1[i]=-1;
                    }else{
                        arr1[i]=st.peek();
                    }
                }
               
            }
            st.add(arr[i]);
        }
        System.out.println(Arrays.toString(arr1));
    }
}

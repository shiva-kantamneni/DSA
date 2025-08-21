package stack;
import java.util.*;
public class AsteroidCollision {
    public static void asteroid(int[] arr){
        Stack<Integer> st=new Stack<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]<0 ){
            while(!st.empty() &&st.peek()>0 && arr[i]!=0 ){
                if(st.peek()<=Math.abs(arr[i])){
                    if (Math.abs(arr[i])==st.peek()) {
                        arr[i]=0;
                    }
                    st.pop();
                }
                else{
                    arr[i]=0;
                } 
            }
            }
            if(arr[i]>0){
            while(!st.empty()&&  st.peek()<0 && arr[i]!=0){
                if(arr[i]>=Math.abs(st.peek())){
                    if (arr[i]==Math.abs(st.peek())) {
                        arr[i]=0;
                    }
                    st.pop();
                }
                else{
                    arr[i]=0;
                }
               

            }
        }
        if(st.empty() && arr[i]!=0){
            st.add(arr[i]);
        }
        else if(arr[i]>0 && st.peek()>0){
            st.add(arr[i]);
        }else if(arr[i]<0 && st.peek()<0){
            st.add(arr[i]);
        }
    }
        System.out.println(st+"hiiii");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        asteroid(arr);


    }
}

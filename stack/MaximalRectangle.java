package stack;
import java.util.*;
public class MaximalRectangle {
    public static int maximalArea(int[][] arr){
        int n=arr.length;
        int m=arr[0].length;
        int[][] psum=new int[n][m];
        int maxArea=0;
        for(int i=0;i<m;i++){
            int sum=0;
            for(int j=0;j<n;j++){
                sum+=arr[j][i];
                if(arr[j][i]==0){
                    sum=0;
                }
                psum[j][i]=sum;
            }
        }
        for(int i=0;i<n;i++){
            maxArea=Math.max(maxArea, maxAreaOpt(psum[i]));
        }
        return maxArea;
    }
    public static int maxAreaOpt(int[] arr){
        int n=arr.length;
        Stack<Integer> st=new Stack<>();
        int max=0;
        for(int i=0;i<n;i++){
            while(!st.empty() && arr[st.peek()]>=arr[i]){
                int ele=st.pop();
                  int pseof=st.empty()?-1:st.peek();
                max=Math.max(max, arr[ele]*(i-pseof-1));
               
            }
            st.add(i);
        }
        while(!st.empty()){
            int nse=n;
            int ele=st.pop();
            int pseof=st.empty()?-1:st.peek();
            max=Math.max(max,arr[ele]*(nse-pseof-1));
            
        }
        return max;
    }

    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[][] arr=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
            arr[i][j]=sc.nextInt();
            }
        }
        System.out.println(maximalArea(arr));

    }
}

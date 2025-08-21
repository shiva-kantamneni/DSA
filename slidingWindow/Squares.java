import java.util.Scanner;
import java.util.Arrays;
public class Squares {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int i=0;
        int j=arr.length-1;
        while(i<j){
            if(Math.abs(arr[i])>Math.abs(arr[j])){
                int temp=Math.abs(arr[i]);
                arr[i]=Math.abs(arr[j]);
                arr[j]=(int)Math.pow(temp,2);

            }else{
                arr[j]=(int)Math.pow(Math.abs(arr[j]),2);
            }
            j--;
        }
        arr[0]=(int)Math.pow(arr[0],2);
        System.out.println(Arrays.toString(arr));
    }
}

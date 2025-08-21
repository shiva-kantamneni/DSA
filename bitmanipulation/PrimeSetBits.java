package bitmanipulation;
import java.util.Scanner;

public class binaryTrips {
    public static int binaryT(int[] arr,int t){
        if(arr.length==1){
            return arr[0];
        }
        int c=0;
        for(int i=arr.length-1;i>=0;i--){
            int r=t/arr[i];
            if(r!=0){
            t-=r;
            c++;
            }
        }
        return c;
    }
    import java.util.*;
public class PrimeSetBits{
    public static boolean prime(int n){
        int j=0;
        for(int i=2;i<n;i++){
            if(n%i==0){
                j++;
            }
        }
        if(j!=0){
            return false;
        }
        return true;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int r=sc.nextInt();
        int c=0;
        for(int i=n;i<=r;i++){
            int min=0;
            while(i>0){
                int r=i%2;
                if(r==1){
                    min++;
                }
                r=r/2;
            }
            if(prime(min)){
                c++;
            }
        }
        System.out.println(c);
    }
}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];   
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int t=sc.nextInt();
        int h=0;
        int k=1;
        while(true){
           
            for(int i=0;i<n;i++){
                int r=k/arr[i];
                h+=r;
            }
            if(h==t){
                break;
            }
            h=0;
            
            k++;
        }
        System.out.println(k);
        System.out.println(binaryT(arr, t));
    }
    
}

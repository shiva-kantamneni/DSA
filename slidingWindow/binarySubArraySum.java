import java.util.Scanner;

public class binarySubArraySum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int t=sc.nextInt();

        int sum=0;
        int l=0,r=0;
        int count=0;
        while(l!=arr.length-1){
            sum+=arr[r];
            while(sum>t && l!=arr.length-1){
                System.out.println(l);
                sum=sum-arr[l];
                l++;
            }
            if(sum==t){
                count++;
            }
            if(r<arr.length-1){
            r++;
            }
        }
        System.out.println(count);
    }
    
}

package bitmanipulation;

import java.util.Scanner;

public class SingleNumber1 {
    public static void singleNumber3(int[] arr){
        int b1=0;
        int b2=0;
        int b3=0;
        for(int i=0;i<arr.length;i++){
            b3=b3^arr[i];
        }
        int num=(b3&b3-1)^b3;
        for(int i=0;i<arr.length;i++){
            if((num&arr[i])==0){
                b1=b1^arr[i];
            }else{
                b2=b2^arr[i];
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int k=0;
        int ans=0;
        for(int i=0;i<32;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if((arr[j] & (1<<i))==1){
                    count++;
                }
            }
            if(count%3!=0){
                ans=ans|(1<<i);
            }
        }
        System.out.println(ans);
        
        
    }
}
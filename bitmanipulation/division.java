package bitmanipulation;

import java.util.Scanner;

public class division {
    public static int divi(int divisor,int dividend){
        if(divisor==dividend){
            return 1;
        }
        boolean sign=true;
        if(divisor>=0 && dividend<0){
            sign=false;
        }else if(dividend >=0 && divisor<0){
            sign=false;
        }
        int n=Math.abs(divisor);
        int q=Math.abs(dividend);
        int ans=0;
        while(n>=q){
            int count=0;
            while(n>=(q<<(count+1))){
                count++;
            }
            ans=ans+(1<<count);
            n=n-(q*(1<<count));
        }
        if(sign==true && ans>=(1<<31)){
            return Integer.MAX_VALUE;
        }else if(sign==false && ans>=(1<<31)){
            return Integer.MIN_VALUE;
        }
        return sign?ans:(-1*ans);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int divisor=sc.nextInt();
        int dividend=sc.nextInt();
        System.out.println(divi(divisor,dividend));
        // String s1="hello";
        // String s2="hello";
        // String s3=s1;
        // s3=s3.concat("world");
        // System.out.println(s1+" "+s2+" "+s3);

    }
    
}

package DP;

import java.util.Scanner;

public class longestCommonSubs {
    public static int Subs(String s1,String s2,int i,int j,int[][] dp){
        if(i<0 || j<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s1.charAt(i)==s2.charAt(j)){
            return dp[i][j]=1+Subs(s1,s2,i-1,j-1,dp);
        }
        return dp[i][j]=Math.max(Subs(s1, s2, i-1, j,dp),Subs(s1, s2, i, j-1,dp));
    }
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str1=sc.next();
        String str2=sc.next();
        int[][] dp=new int[str1.length()+1][str2.length()+1];
        // for(int i=0;i<str1.length();i++){
        //     for(int j=0;j<str2.length();j++){
        //         dp[i][j]=-1;
        //     }
        // }
        for(int i=0;i<str1.length()+1;i++){
            dp[i][0]=0;
        }
        for(int j=0;j<str2.length()+1;j++){
            dp[0][j]=0;
        }
        for(int i=1;i<str1.length()+1;i++){
            for(int j=1;j<str2.length()+1;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];


                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        int i=str1.length();
        int j=str2.length();
        String res="";
        while(i>0 && j>0){
            if(str1.charAt(i-1)==str2.charAt(j-1)){
                res=str1.charAt(i-1)+""+res;
                i=i-1;
                j=j-1;
            }else if(dp[i-1][j] >dp[i][j-1]){
                i=i-1;

            }else{
                j=j-1;
            }

        }
        System.out.println(res);
        System.out.println(dp[str1.length()][str2.length()]);

    }
}

package Recurrsion;

import java.util.Scanner;

public class PrintNto1 {
    public static void f1(int n,int ne){
        if(n==ne){
            return;
        }
        f1(n,ne+1);
        System.out.println(ne);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        f1(n,1);
    }
}

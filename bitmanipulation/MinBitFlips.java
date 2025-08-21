package bitmanipulation;
import java.util.Scanner;

public class MinBitFlips {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int r=sc.nextInt();
        int c=0;
        while(n>0 || r>0){
            if((n&1)!= (r&1)){
                c++;
            }
            n=n>>1;
            r=r>>1;
        }
        System.out.println(c);
        //Another method
        int a=n^r;
        int count=0;
        while(a>0){
            if((a&1)==1){
                count++;
            }
            a=a>>1;
        }
        System.out.println(count);
    }
    
}

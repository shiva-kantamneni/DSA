import java.util.Scanner;

public class LongSubs {
    public static int Subs(String str1,String str2,int i,int j,int[] max,int c){
        if(i<0 || j<0){
            return c;
        }
        if(str1.charAt(i)==str2.charAt(j)){
            return Subs(str1, str2, i-1, j-1, max, c+1);
        }
        max[0]=Math.max(c, max[0]);
        return max[0]=Math.max(max[0], Math.max(Subs(str1, str2, i-1, j, max, 0),Subs(str1, str2, i, j-1, max, 0)));

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str1=sc.next();
        String str2=sc.next();
        int[] max=new int[]{0};
        Subs(str1,str2,str1.length()-1,str2.length()-1,max,0);
        System.out.println(max[0]);
    }
}

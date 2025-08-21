import java.util.*;
public class SubString {
    public static void Subs(String str,int s,int e){
       if(s==str.length()){
        return;
       }
       if(e>str.length()){
        Subs(str, s+1, s+2);
        return;
       }
       System.out.println(str.substring(s, e));
       Subs(str, s, e+1);

        
       
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        Subs(str,0,1);

    }
}

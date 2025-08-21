import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Noofsubstrings {
    public static int noof(String str){
        int c=0;
        for(int i=0;i<str.length();i++){
            HashSet<Character> set=new HashSet<>();
            for(int j=i;j<str.length();j++){
                set.add(str.charAt(j));
                if(set.size()==3){
                    c=str.length()-j+c;
                    break;
                }
            }
        }
        return c;
    }
    public static int noofOpt(String str){
        int c=0;
        HashMap<Character,Integer> map=new HashMap<>();
        int l=0,r=0;
        while(r<str.length()){
            map.put(str.charAt(r),map.getOrDefault(str.charAt(r), 0)+1);
            while(map.size()==3){
                c=str.length()-r+c;
                map.put(str.charAt(l),map.get(str.charAt(l))-1);
                if(map.get(str.charAt(l))==0){
                    map.remove(str.charAt(l));
                }
                l++;
            }
            r++;
        }
        return c;
    }
    public static int min(int a,int b,int c){
        if(a>b && a>c){
            return a;
        }else if(b>a && b>c){
            return b;
        }else{
            return c;
        }
    }
    public static int nofOptSubs(String s){
        int[] lastseen={-1,-1,-1};
        int count=0;
        for(int i=0;i<s.length();i++){
            lastseen[s.charAt(i)-'a']=i;
            if(lastseen[0]!=-1 && lastseen[1]!=-1 && lastseen[2]!=-1){
                count=count+(1+min(lastseen[0],lastseen[1],lastseen[2]));
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();

        System.out.println(noof(str));
        System.out.println(noofOpt(str));
        System.out.println(nofOptSubs(str));
    }
}

package slidingWindow;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class longestKdistinct {
    public static int subs(String str,int k){
        int len=0;
        for(int i=0;i<str.length();i++){
            HashSet<Character> s=new HashSet<>();
            int l=0;
            for(int j=i;j<str.length();j++){
                s.add(str.charAt(j));
                if(s.size()>k){
                    break;
                }
                l++;
                len=Math.max(l, len);
            }

        }
        return len;
    }
        public static int subAllChar(String str){
            int len=0;
            for(int i=0;i<str.length();i++){
                HashSet<Character> s=new HashSet<>();
                for(int j=i;j<str.length();j++){
                    s.add(str.charAt(j));
                    
                    
                    if(s.size()==3){
                        len++;
                       
                    }
                    
                }
    
            }
            return len;
        }
        public static int subAllCharOpt(String str){
            int len=0;
            int l=0;
            int r=0;
            HashMap<Character,Integer> hash=new HashMap<>();
            while(r<str.length()){
                hash.put(str.charAt(r),hash.getOrDefault(str.charAt(r), 0)+1);
                if(hash.size()==3){
                    len=len+str.length()-r;
                    hash.put(str.charAt(l), hash.get(str.charAt(l))-1);
                    l++;
                    
                }
               
                r++;
            }
            return len;
        }
    public static int subsOpt(String str,int k){
        int len=0;
        int l=0;
        int r=0;
        HashMap<Character,Integer> hash=new HashMap<>();
        while(r<str.length()){
            hash.put(str.charAt(r), hash.getOrDefault(str.charAt(r), 0)+1);
            if(hash.size()>k){
                hash.put(str.charAt(l), hash.get(str.charAt(l))-1);
                if(hash.get(str.charAt(l))==0){
                    hash.remove(str.charAt(l));
                }
                l++;
            }
            len=Math.max(len, r-l+1);
            r++;
        }
        return len;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        int k=sc.nextInt();
        System.out.println(subAllChar(str));
        System.out.println(subAllCharOpt(str));
        System.out.println(subsOpt(str, k));
        System.out.println(subs(str,k));
    }
}

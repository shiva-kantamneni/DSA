package slidingWindow;

import java.util.HashMap;
import java.util.Scanner;

public class longestSubstring {
    public static int longest(String str){
        HashMap<Character,Integer> hash=new HashMap<>();
        int l=0,r=0;
        int n=str.length();
        int len=0;
        while(r<n){
            if(hash.containsKey(str.charAt(r))){
                l=Math.max(hash.get(str.charAt(r))+1, l);

            }
            hash.put(str.charAt(r),r);
            len=Math.max(len, r-l+1);
            r++;

        }
        return len;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        System.out.println(longest(str));
    }
    
}

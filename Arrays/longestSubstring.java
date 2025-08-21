package Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class longestSubstring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String st=sc.next();
        StringBuilder str=new StringBuilder("");
        ArrayList<Character> ch=new ArrayList<>();
        int l=0;
        int r=0;
        StringBuilder str1=new StringBuilder("");
        while(r<st.length()){
            if(ch.contains(st.charAt(r))){
                if(str1.length()<str.length()){
                    str1=str;
                }
                str=new StringBuilder("");
                ch.clear();
            }
            else{
                str.append(st.charAt(r));
                r++;


            }
        }
        System.out.println(str1);
    }
    
}

package stack;

import java.util.Scanner;
import java.util.Stack;


public class PostfixToInfix {
    public static String prefixToInfix(String str){
        Stack<String> st=new Stack<>();
        for(int i=str.length()-1;i>=0;i--){
            char ch=str.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                st.add(ch+"");
            }else{
                String newStr="("+st.pop()+ch+st.pop()+")";
                st.add(newStr);
            }
        }
        return st.peek();
    }
    public static String postfixToprefix(String str){
        Stack<String> st=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                st.add(ch+"");
            }else{
                String t1=st.pop();
                String t2=st.pop();
                String newStr=ch+t2+t1;
                st.add(newStr);
            }
        }
        return st.peek();
    }
    public static String prefixTopostfix(String str){
        Stack<String> st=new Stack<>();
        for(int i=str.length()-1;i>=0;i--){
            char ch=str.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                st.add(ch+"");
            }else{
                String t1=st.pop();
                String t2=st.pop();
                String newStr=t1+t2+ch;
                st.add(newStr);
            }
        }
        return st.peek();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        // Stack<String> st=new Stack<>();
        // for(int i=0;i<str.length();i++){
        //     char ch=str.charAt(i);
        //     if(Character.isLetterOrDigit(ch)){
        //         st.add(ch+"");
        //     }else{
        //         String t1=st.pop();
        //         String t2=st.pop();
        //         String newStr="("+t2+ch+t1+")";
        //         st.add(newStr);
        //     }
        // }
        // System.out.println(st.peek());
        System.out.println(prefixToInfix(str));
    }
}

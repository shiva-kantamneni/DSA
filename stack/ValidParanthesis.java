package stack;

import java.util.Scanner;
import java.util.Stack;

public class ValidParanthesis {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        Stack<Character> st=new Stack<>();
        boolean flag=true;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='(' || str.charAt(i)=='{' || str.charAt(i)=='['){
                st.add(str.charAt(i));
            }else if(str.charAt(i)==')' && st.peek()=='('){
                st.pop();
                
            }else if(str.charAt(i)=='}' && st.peek()=='{'){
                st.pop();
                
            }else if(str.charAt(i)==']' && st.peek()=='['){
                st.pop();
                
            }else{
                flag=false;
                System.out.println("Not valid paranthesis");
                break;
            }
        }
        if(flag){
            System.out.println("valid paranthesis");
        }

    }
    
}

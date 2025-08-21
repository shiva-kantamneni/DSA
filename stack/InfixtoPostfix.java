package stack;
import java.util.*;
public class InfixtoPostfix {
    public static int priority(char x){
        if(x=='^'){
            return 3;
        }
        if(x=='*' || x=='/'){
            return 2;
        }
        if(x=='+' || x=='-'){
            return 1;
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        Stack<Character> st=new Stack<>();
        StringBuilder newSt=new StringBuilder("");
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)>='a' && str.charAt(i)<='z' || str.charAt(i)<='9' && str.charAt(i)>='0'){
                newSt.append(str.charAt(i));
            }
            else if(str.charAt(i)=='('){
                st.add(str.charAt(i));
            }
            else if(str.charAt(i)==')'){
                while (!st.empty() && st.peek()!='(') {
                    newSt.append(st.pop());
                }
                st.pop();
            }else{
                while(!st.empty() && priority(str.charAt(i))<=priority(st.peek())){
                    newSt.append(st.pop());
                }
                st.add(str.charAt(i));
            }
        }
        while (!st.empty()) {
            newSt.append(st.pop());
            
        }
        System.out.println(newSt);
    }
}

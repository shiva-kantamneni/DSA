package stack;
import java.util.*;

class Pair{
    int value;
    int min;
    Pair(int val,int min){
        this.value=val;
        this.min=min;
    }

}
public class MinStack {
    Stack<Pair> st=new Stack<>(); 
    void push(int n){
        if(st.empty()){
            st.add(new Pair(n, n));
        }else{
            Pair p=st.peek();
            if(p.min>n){
                st.add(new Pair(n, n));
            }else{
            st.add(new Pair(n, p.min));
            }
        }
    }
    int minStack(){
        if(st.empty()){
            return 0;
        }
        return st.peek().min;
    }
    void pop(){
        st.pop();
    }
    int top(){
        return st.peek().value;
    }
    public static void main(String[] args) {
        MinStack m=new MinStack();
        m.push(1);
        m.push(2);
        m.push(-1);

        m.push(5);
        m.push(2);
        System.out.println(m.minStack());

    }
}
class MinStackOpt{
    Stack<Integer> st=new Stack<>();
    int min;
    void push(int val){
        if(st.empty()){
            min=val;
            st.add(val);
        }else{
            if(val>min){
                st.add(val);
            }else{
                st.add(2*val-min);
                min=val;
            }
        }
    }
    int top(){
        if(st.peek()>min){
            return st.peek();
        }else{
            return min;
        }
    }
    void pop(){
        if(st.empty()){
            return;
        }
        int n=st.pop();
        if(n<min){
            min=2*min-n;
        }
    }
    int getMin(){
        return min;
    }
}

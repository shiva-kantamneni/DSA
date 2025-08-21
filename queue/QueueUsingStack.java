package queue;

import java.util.Stack;

public class QueueUsingStack {
    Stack<Integer> s=new Stack<>();
    Stack<Integer> s1=new Stack<>();
    public void insert(int num){
        for(int i=0;i<s.size();i++){
            s1.push(s.pop());
        }
        s.push(num);
        for(int i=0;i<s1.size();i++){
            s.push(s1.pop());
        }
    }
    public void remove(){
        s.pop();
    }
    public int top(){
        return s.peek();
    }
}

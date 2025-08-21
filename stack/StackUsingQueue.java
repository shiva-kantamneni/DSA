package stack;
import java.util.LinkedList;
// import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class StackUsingQueue {
    Queue<Integer> q=new LinkedList<>();

    public void push(int num){
        int s=q.size();
        q.add(num);
        for(int i=1;i<s;i++){
            q.add(q.peek());
            q.poll();
        }
    }
    public void pop(){
        q.poll();
    }
    public void top(){
        q.peek();
    }
    
    
}

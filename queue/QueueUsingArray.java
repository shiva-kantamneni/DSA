package queue;

public class QueueUsingArray {
    int start=-1;
    int end=-1;
    int queue[];
    int cursize=0;
    int size=10;
    QueueUsingArray(){
        queue=new int[10];
    }
   public void push(int x){
    if(cursize>10){
        System.out.println("Queue is full");
        return;
    }
    if(cursize==0){
        start=0;
        end=0;
        queue[start]=x;
    } else{
        end=(end+1)%size;
        queue[end]=x;
    }
    cursize++;
   }
   public int topMost(){
    if(cursize==0){
        System.out.println("Stack doesnt have any element");
        return 0;
    }
    return queue[start];
   }
   public void pop(){
    if(cursize==0){
        System.out.println("No elements to delete");
        return;

    }
    if(cursize==1){
        start=end=-1;
    }else{
        start=(start+1)%size;
    }
    cursize-=1;
   }
   public int size(){
    return cursize;
   }
   public void printStack(){
    int n=start;
    while (true) {
        System.out.println(queue[n]);
        n=(n+1)%size;
        
    }

   }

   
}
class test{
    public static void main(String[] args) {
        QueueUsingArray st=new QueueUsingArray();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.printStack();
    }
}

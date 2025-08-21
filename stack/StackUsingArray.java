package stack;

public class StackUsingArray {
    int top=-1;
    int stack[];
    StackUsingArray(){
        stack=new int[10];
    }
   public void push(int x){
    if( top>=10){
        System.out.println("Stack is full");
    }else{
    top=top+1;
    stack[top]=x;
    }
   }
   public int topMost(){
    if(top==-1){
        System.out.println("Stack doesnt have any element");
        return 0;
    }
    return stack[top];
   }
   public void pop(){
    if(top==-1){
        System.out.println("No elements to delete");

    }else{
        top=top-1;
    }
   }
   public int size(){
    return top+1;
   }
   public void printStack(){
    for(int i=top;i>=0;i--){
        System.out.println(stack[i]);
    }
   }

   
}
class test{
    public static void main(String[] args) {
        StackUsingArray st=new StackUsingArray();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.printStack();
    }
}

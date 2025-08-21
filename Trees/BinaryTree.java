package Trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
class pair{
    Node first;
    int second;
    public pair(Node f,int s){
        this.first=f;
        this.second=s;
    }
}
class Pair{
    Node n;
    int height;
    public Pair(Node f,int s){
        this.n=f;
        this.height=s;
    }
}
class Node
{
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
    }
}
public class BinaryTree {
    public static void preOrder(Node n){
        if(n==null){
            return;
        }
        System.out.println(n.data);
        preOrder(n.left);
        preOrder(n.right);
    }
    public static void inOrder(Node n){
        if(n==null){
            return;
        }
        inOrder(n.left);
        System.out.println(n.data);
        inOrder(n.right);
    }
    public static void postOrder(Node n){
        if(n==null){
            return;
        }
        postOrder(n.left);
        postOrder(n.right);
        System.out.println(n.data);
    }
    public static void lol(Node n){
        Queue<Node> q=new LinkedList<>();
        q.add(n);
        ArrayList<ArrayList<Integer>> l=new ArrayList<>();
        while(!q.isEmpty()){
            int s=q.size();
            ArrayList<Integer> ll=new ArrayList<>();
            for(int i=0;i<s;i++){
                if(q.peek().left!=null){
                    q.add(q.peek().left);

                }
                if(q.peek().right!=null){
                    q.add(q.peek().right);
                    
                }
                ll.add(q.poll().data);

            }
            l.add(ll);


        }
        for(ArrayList t:l){
            System.out.println(t);
        }

    }
    public static void iterPre(Node n){
        Stack<Node> st=new Stack<>();
        if(n==null){
            return;
        }
        st.add(n);
        while(!st.empty()){
            Node newn=st.pop();
            if(newn.right!=null){
                st.add(newn.right);
            }
            if(newn.left!=null){
                st.add(newn.left);
            }
            System.out.println(newn.data);
        }
    }
    public static void iterIn(Node n){
        Stack<Node> st=new Stack<>();
        Node newn=n;
        while(true){
           if(newn!=null){
            st.push(newn);
            newn=newn.left;
           }else{
            if(st.isEmpty()){
                break;
            }
            newn=st.pop();
            System.out.println(newn.data);
            newn=newn.right;
           }

        }
    }
    public static void iterPost(Node n){
        Stack<Node> st1=new Stack<>();
        Stack<Node> st2=new Stack<>();
       st1.push(n);
       while(!st1.isEmpty()){
            n=st1.pop();
            st2.add(n);
            if(n.left!=null)
            {
                st1.push(n.left);
            }
            if(n.right!=null)
            {
                st1.push(n.right);
            }
       }
       while (!st2.isEmpty()) {
        System.out.println(st2.pop());

        
       }
       return;
    }
    public static void allOrder(Node n){
        List<Integer> l=new ArrayList<>();
        List<Integer> l1=new ArrayList<>();
        List<Integer> l2=new ArrayList<>();
        Stack<pair> st=new Stack<>();
        st.push(new pair(n, 1));
        while (!st.isEmpty()) {
            pair it=st.pop();
            if(it.second==1){
                l.add(it.first.data);
                it.second++;
               st.push(it);
               if(it.first.left!=null){
                st.push(new pair(it.first.left, 1));
               }
            }
            else if(it.second==2){
                l1.add(it.first.data);
                it.second++;
               st.push(it);
               if(it.first.right!=null){
                st.push(new pair(it.first.right, 1));
               }
            }
            else{
                l2.add(it.first.data);
            }
           
        }




    }
    public static int height(Node root){
        Queue<Pair>q=new LinkedList<>();
        if(root==null){
            return 0;
        }
        int max=1;
        q.add(new Pair(root,1));
        while(!q.isEmpty()){
            int n=q.size();
            for(int i=0;i<n;i++){
                Pair p=q.poll();
                if(p.n.left==null && p.n.right==null){
                    max=Math.max(max,p.height);
                }
                if(p.n.left!=null){
                    q.add(new Pair(p.n.left,p.height+1));
                }
                if(p.n.right!=null){
                    q.add(new Pair(p.n.right,p.height+1));
                }
                
            }
        }
        return max;
    }
    public static int heightRec(Node n){
        int height=maxHeight(n);
        return height;
    }
    
    static int maxH=0;
   public static int maxHeight(Node n){
    if(n==null){
        return 0;
    }
    int lh=maxHeight(n.left);
    int rh=maxHeight(n.right);
    System.out.println(lh+rh+"   "+"hi");
    return 1+Math.max(lh, rh);
   }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(5);
        root.left.left.left=new Node(6);
        System.out.println("pre");
        preOrder(root);
        System.out.println("in");
        inOrder(root);
        System.out.println("post");
        postOrder(root);
        System.out.println("lol");
        lol(root);
        heightRec(root);
        

    }
}

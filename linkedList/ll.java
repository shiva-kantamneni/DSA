package linkedList;

import java.util.Scanner;
import java.util.Stack;
 class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class ll { 
    Node head;
    int size;
    ll(){
        head=null;
        size=0;
    }
    public void insert(Node node){
        if(head==null){
            head=node;
            size++;
        }else{
            node.next=head;
            head=node;
            size++;
        }

    }
    public void insertHead(Node node){
        node.next=head;
        head=node;
        size++;
    }
    public void insertLast(Node node){
        Node temp=head;
        while (temp.next!=null) {
            temp=temp.next;
            
        }
        temp.next=node;
    }
    public void insertValue(int val,Node d){
        Node temp=head;
        while (temp.data!=val) {
            temp=temp.next;
            
        }
        d.next=temp.next;
        temp.next=d;
    }
    public void print(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public void segregateEvenOdd(){
        Node temp=head.next.next;
        Node temp1=head.next;
        while(temp!=null){
            int d=temp.data;
            temp.data=temp1.data;
            temp1.data=d;
            temp1=temp1.next;
            temp=temp.next.next;
        }

    }
    public boolean search(int data){
        Node temp=head;
        while(temp!=null){
            if(temp.data==data){
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    public int length(){
        return size;
    }
    public void deleteHead(){
        if(head!=null){
            System.out.println("head Deleted");
            head=head.next;
        }
    }
    public void deleteLast(){
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
        System.out.println("Last deleted");
    }
    public void deleteValue(int val){
        Node temp=head;
        while(temp.next.data!=val){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        System.out.println("Value deleted");
    }
    public void reverse(){
        Node temp=null;
        Node temp1=head;
        Node temp2=head.next;
        while(temp1.next!=null){
            temp1.next=temp;
            temp=temp1;
            temp1=temp2;
            temp2=temp2.next;

        }
        temp1.next=temp;
        head=temp1;
    }
    public void deletePosition(int pos){
        if(pos==1){
            deleteHead();
            return;
        }else if(pos==size){
            deleteLast();
            return;
        }
        if(pos<=size){
            Node temp=head;
            int i=2;
            while(i<=pos-1){
                temp=temp.next;
                i++;
            }
            temp.next=temp.next.next;
        }
    }
    public void add(){
        Node temp=head;
        int n=addOne(temp);
        if(n==1){
            Node node=new Node(n);
            node.next=head;
            head=node;
        }
    }
    public int addOne(Node head){
        if(head.next==null){
            int n=head.data+1;
            head.data=n%10;

            return n/10;
        }
        int a=addOne(head.next);
        if(a==0){
            return 0;
        }
        int n=head.data+1;
        head.data=n%10;
        return n/10;


    }
    public void removeNthNode(int n){
        int k=size-n;
        Node temp=head;
        if(k==1){
            head=head.next;
            return;
        }
        while(k>1){
            k--;
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    public void removeNthOpt(int n){
        Node temp=head;
        Node temp1=head;
        for(int i=0;i<n;i++){
            temp=temp.next;
        }
        while(temp.next!=null){
            temp1=temp1.next;
            temp=temp.next;
        }
        temp1.next=temp1.next.next;
    }
    public void deleteMiddle(){
        Node temp=head;
        Node temp1=head;
        Node temp2=null;
        while(temp1!=null && temp1.next!=null){
            temp2=temp;
            temp=temp.next;
           
            temp1=temp1.next.next;
        }
        temp2.next=temp.next;
    }
    public boolean palindrome(){
        Stack<Integer> s=new Stack<>();
        Node temp=head;
        int n=size/2;
        while(n>0){
            s.add(temp.data);
            temp=temp.next;
            n--;
        }
        if(size%2==1){
            temp=temp.next;
            // System.out.println(temp.data);
        }
        while(temp!=null){
            if(temp.data!=s.pop()){
                return false;
            }
            temp=temp.next;
        }
        return true;

    }
    public boolean palindromeOpt(){
        int n=size/2;
        Node temp=head;
        for(int i=0;i<=n;i++){
            temp=temp.next;
        }
        Node head2=temp;
        Node temp1=null;
        Node temp2=temp.next;
        while (temp.next!=null) {
            temp.next=temp1;
            temp1=temp;
            temp=temp2;
            temp2=temp2.next;
        }
        temp.next=temp1;
        head2=temp;
        // System.out.println("half reverse");
        // print();
        while(n>0){
            if(head.data!=head2.data){
                return false;

            }
            n--;
            System.out.println(head2.data);
            head=head.next;
            head2=head2.next;
            
        }
        return true;


    }
    public static void main(String[] args) {
        ll l=new ll();
       l.insert(new Node(9));
       l.insert(new Node(9));
       l.insert(new Node(9));
       l.insert(new Node(9));
       l.insert(new Node(9));
    //    l.print();
    //    l.deleteMiddle();
    // l.removeNthNode(4);
    // l.removeNthOpt(2);
    //    System.out.println("After middle Delete");
        // System.out.println(l.palindromeOpt());
    //    l.print();
       l.add();
       l.print();
      


    }
    
}

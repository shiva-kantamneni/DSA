package linkedList;
class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;

    }
}

public class dll {
    Node head;
    Node last;
    dll(){
        head=null;
        last=null;
    }
    public void insert(Node n){
        if(head==null && last==null){
            head=n;
            last=n;
        }else{
            last.next=n;
            n.prev=last;
            last=n;
        }
    }
    public void insertStart(Node n){
        if(head==null && last==null){
            head=n;
            last=n;
        }
        head.prev=n;
        n.next=head;
        head=n;
    }
    public void insertValue(int val,Node n){
        if(val==head.data){
            insertStart(n);
                }
        Node temp=head;
        while(temp.data!=val){
            temp=temp.next;
        }
        n.next=temp.next;
        temp.next.prev=n;
        temp.next=n;
    }
    public void print(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public void deleteHead(){
        if(head==null){
            return;

        }
        head.next.prev=null;
        head=head.next;

    }
    public void deleteLast(){
        if(last==null){
            return;
        }
        last.prev.next=null;
        last=last.prev;
    }
    public void deleteValue(int val){
        Node temp=head;
        while(temp.next.data!=val){
            temp=temp.next;
        }
       temp.next.next.prev=temp;
       temp.next=temp.next.next;

    }
    public void reverse(){
       Node temp=head;
    //    Node temp1=head.next;
       Node temp2=null;
       while(temp.next!=null){
        temp.prev=temp.next;
        temp.next=temp2;
        temp2=temp;
        // temp=temp1;
        // temp1=temp1.next;
        temp=temp.prev;
        // System.out.println(temp.data);
       }
       temp.prev=null;
       temp.next=temp2;
       head=temp;
    }

     public static void main(String[] args) {
        dll l=new dll();
        l.insert(new Node(1));
        l.insert(new Node(2));
        l.insert(new Node(3));
        l.insert(new Node(4));
        l.insert(new Node(5));
        l.insert(new Node(7));
        l.insert(new Node(6));
        l.insertValue(3,new Node(9));
        l.print();
        // l.deleteLast();
        // // l.deleteValue(3);
        // l.print();
        System.out.println("Rev");
        l.reverse();
        l.print();
    }
}

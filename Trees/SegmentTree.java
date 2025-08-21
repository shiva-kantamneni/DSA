 package Trees;
 class SegmentTree {
    public static void main(String[] args){
        int[] arr={3,8,6,7,-2,-8,4,9};
        SegmentTree tree=new SegmentTree(arr);
        // tree.display();
        System.out.println(tree.query( 0, 5));

    }
    private static class Node{
        int data;
        int li;
        int ri;
        Node left;
        Node right;
        Node(int li,int ri){
          
            this.li=li;
            this.ri=ri;
        }


    }
    Node root;
    public SegmentTree(int[] arr){
        //create tree using array
        this.root=constructTree(arr,0,arr.length-1);
    }
    public Node constructTree(int[] arr,int s,int e){
        if(s==e){
            Node leaf=new Node(s, e);
            leaf.data=arr[s];
            return leaf;
        }
        //create new node with index we are at
        Node node=new Node(s, e);
        int mid=(s+e)/2;
        node.left=constructTree(arr, s, mid);
        node.right=constructTree(arr, mid+1, e);
        node.data=node.left.data+node.right.data;
        return node;
    }
    public int query(int s,int e){
        return query(root, s, e);
    }
    public int query(Node root,int s,int e){
        if(root.li>=s && root.ri<=e){
            return root.data;
        }
        else if(s>root.ri ||e<root.li ){
            return 0;
            
        }
        else{
            return query(root.left, s, e)+query(root.right, s, e);
        }
        
    }
    public void helper(Node node,int index,int val){
        node.data=update(node, index, val);
    }
    public int update(Node node,int index,int value){
        if(index>=node.li && index<=node.ri){
            if(index==node.li && index==node.ri){
                node.data=value;
                return node.data;
            }else{
                int left=update(node.left, index, value);
                int right=update(node.right, index, value);
                node.data=left+right;
                return node.data;
            }
        }
        return node.data;
    }
    public void display(){
        display(this.root);
    }
    private void display(Node node){
        String str = "";

    if(node.left != null) {
      str = str + "Interval=[" + node.left.li + "-" + node.left.ri + "] and data: " + node.left.data + " => "; 
    } else {
      str = str + "No left child";
    }

    // for current node
    str = str + "Interval=[" + node.li + "-" + node.ri + "] and data: " + node.data + " <= "; 
    
    if(node.right != null) {
      str = str + "Interval=[" + node.right.li + "-" + node.right.ri + "] and data: " + node.right.data; 
    } else {
      str = str + "No right child";
    }

    System.out.println(str + '\n');

    // call recursion
    if(node.left != null) {
      display(node.left);
    }

    if(node.right != null) {
      display(node.right);
    }
    }
}

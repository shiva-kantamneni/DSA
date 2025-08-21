package Trees;
public class FenwickTree {
    private int BIT[];
    private int n;
    public FenwickTree(int[] arr){
        this.n=arr.length;
        BIT=new int[n+1];
        for(int i=0;i<n;i++){
            update(i,arr[i]);
        }


    }
    public void update(int i,int val){
        i++;
        while(i<=n){
            BIT[i]+=val;
            i+=(i&-i);

        }
    }
    public int preSum(int i){
        
        int sum=0;
        while(i>0){
            sum+=BIT[i];
            i-=(i&-i);
        }
        return sum;
    }
    public int rangeSum(int l,int r){
        return preSum(r)-preSum(l-1);
    }
    public void printBIT() {
        for (int i = 1; i <= n; i++) {
            System.out.print(BIT[i] + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        int[] arr = {4, 8, 6, 7, -2, -8, 4, 9};
        FenwickTree ft = new FenwickTree(arr);
        System.out.println(ft.preSum(3));
        System.out.println(ft.rangeSum(1,5));

    }

    
}
 



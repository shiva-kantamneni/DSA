import java.util.Scanner;

public class SelectionSort {
    public static void selectSort(int[] arr){
        int n=arr.length;
        for(int i=0;i<=n-2;i++){
            int ind=findMin(arr, i, n-1);
            int temp=arr[ind];
            arr[ind]=arr[i];
            arr[i]=temp;
        }
    }
    public static int findMin(int[] arr,int s,int e){
        int min=Integer.MAX_VALUE;
        int index=-1;
        for(int i=s;i<=e;i++){
            if(arr[i]<min){
                index=i;
                min=arr[i];
            }
        }
        return index;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        selectSort(arr);
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
}

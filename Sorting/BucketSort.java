import java.util.*;
public class BucketSort {
    public static void applySort(int[] arr,int bucketSize){
        if(arr==null || arr.length==0 || bucketSize<0){
            return;
        }
        int minValue=arr[0];
        int maxValue=arr[0];
        for(int i:arr){
            if(i>maxValue){
                maxValue=i;
            }else if(i<minValue){
                minValue=i;
            }
        }
        double range=Math.ceil((double)(maxValue-minValue)+1)/bucketSize;

        List<Integer>[] buckets=new LinkedList[bucketSize];
        for(int i=0;i<bucketSize;i++){
            buckets[i]=new LinkedList<>();
        }
        for(int value:arr){
            int ind=(int)((value-minValue)/range);
            buckets[ind].add(value);

        }
        for(List<Integer> bucket:buckets){
            Collections.sort(bucket);
        }
        int index=0;
        for(List<Integer> bucket:buckets){
            for(int i:bucket){
                arr[index++]=i;
            }
        }

    }
    public static void main(String[] args){
        int[] arr=new int[5];
        int j=0;
        for(int i=5;i>=1;i--){
            arr[j]=i;
            j++;
        }
        applySort(arr, 10);
        System.out.println(Arrays.toString(arr));

    } 
}

import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;
public class fruits {
    public static int fruitsCount(int[] arr){
        int k=2;
        int l=0;
        int r=0;
        ArrayList<Integer> lis=new ArrayList<>();
        int len=0;
        int i=0;
        while(r<arr.length){
            if(!lis.contains(arr[r])&& lis.size()<k){
                i=r;
                lis.add(arr[r]);
            }else if(lis.size()>=k){
                l=i;
                len=Math.max(len, len-i);
                lis.remove(0);
            }
            
            len=Math.max(len, r-l+1);
            r++;
            System.out.println(len+"hiii");
        }
        return len;
    }
    public static int fruitsCo(int[] arr){
        int k=2;
        int l=0;
        int r=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        int len=0;
        while(r<arr.length){
            map.put(arr[r], map.getOrDefault(arr[r], 0)+1);
            while(map.size()>k){
                map.put(arr[l], map.get(arr[l])-1);
                if(map.get(arr[l])==0){
                    map.remove(arr[l]);
                }
                l++;
            }
            len=Math.max(r-l+1, len);
            r++;

        }
        return len;
    }
    public static int fruitsCoMap(int[] arr){
        int k=2;
        int l=0;
        int r=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        int len=0;
        while(r<arr.length){
            map.put(arr[r], map.getOrDefault(arr[r], 0)+1);
            if(map.size()>k){
                map.put(arr[l], map.get(arr[l])-1);
                if(map.get(arr[l])==0){
                    map.remove(arr[l]);
                }
                l++;
            }
            if(map.size()<=k){
            len=Math.max(r-l+1, len);
            }
            r++;
            System.out.println(r);

        }
        return len;
    }
    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int t=2;
        int len=0;
        for(int i=0;i<arr.length;i++){
            int length=0;
            ArrayList<Integer> l=new ArrayList<>();
            for(int j=i;j<arr.length;j++){
                if(l.contains(arr[j])){
                    length++;
                }
                else if(!l.contains(arr[j])&& l.size()<t){
                    l.add(arr[j]);
                    length++;
                }else{
                    break;
                }
                len=Math.max(length, len);
            }
        }
        System.out.println(fruitsCount(arr));
        System.out.println(fruitsCoMap(arr));
        System.out.println(len);
    }
}

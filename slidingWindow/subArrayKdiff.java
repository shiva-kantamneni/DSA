import java.util.HashMap;
import java.util.Scanner;

public class subArrayKdiff {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter number of cons");
        int k=sc.nextInt();
        int c=0;
        HashMap<Integer,Integer> hash=new HashMap<>();
        int l=0,r=0;
        while (r<arr.length) {
            hash.put(arr[r],hash.getOrDefault(arr[r], 0)+1);
            while(hash.size()>k){
                hash.put(arr[l], hash.get(arr[l])-1);
                
                if(hash.get(arr[l])==0){
                    hash.remove(arr[l]);
                    
                }
                l++;
                if(hash.size()>k){
                    c++;
                }

            }
            if(hash.size()==3){
                c++;
            }
            r++;
           
            
        }
        System.out.println(c);
    }
    
}

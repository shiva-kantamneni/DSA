import java.util.HashMap;
import java.util.Scanner;

public class longestRepeating {
    public static int longest(String str,int t){
        int len=0;
        int l=0,r=0;
        HashMap<Character,Integer> hs=new HashMap<>();
        int max=0;
        while(r<str.length()){
            hs.put(str.charAt(r), hs.getOrDefault(str.charAt(r), 0)+1);
            max=Math.max(hs.get(str.charAt(r)), max);
            int changes=r-l+1-max;
            if(changes>t){
                hs.put(str.charAt(l), hs.get(str.charAt(l))-1);
                l++;
                max=Math.max(hs.get(str.charAt(l)), max);
                changes=r-l+1-max;
                
            }
            if(changes<=t){
                len=Math.max(len, r-l+1);
                System.out.println(len);
            }
            r++;

        }
        return len;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        int len=0;
        int k=sc.nextInt();
        for(int i=0;i<str.length();i++){
            HashMap<Character,Integer> hash=new HashMap<>();
            int sum=0;
            for(int j=i;j<str.length();j++){
                hash.put(str.charAt(j), hash.getOrDefault(str.charAt(j),0)+1);
               sum=Math.max(sum, hash.get(str.charAt(j)));
               int changes=j-i+1-sum;
               if(changes<=k){
                len=Math.max(len, j-i+1);
               }else{
                break;
               }
            }
        }
        System.out.println(longest(str, k));
        System.out.println(len);
    }
}

import java.util.*;
public class minimumWindowSliding {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        String st=sc.next();
        int min=Integer.MAX_VALUE;
        for(int i=0;i<str.length();i++){
           ArrayList<Character> hash=new ArrayList<>();
            for(int j=i;j<str.length();j++){
                char ch=str.charAt(j);
                if(st.contains(ch+"")){
                    hash.add(ch);
                    System.out.println(hash);
                }
                if(hash.size()==st.length()){
                    min=Math.min(min, j-i+1);
                    break;
                }
              

            }
        }
        System.out.println(min);

    }
}

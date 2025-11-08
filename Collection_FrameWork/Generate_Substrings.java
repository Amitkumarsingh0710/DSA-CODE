
import java.util.*;

public class Generate_Substrings {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.println("Enter the length of the substring:");
        int k = inp.nextInt();
        inp.nextLine();
        //String  str1 = "";
        System.out.println("Enter the 1st String:");
        String str1 = inp.next();
        inp.nextLine();

        //String  str2 = "";
        System.out.println("Enter the 2nd String:");
        String str2 = inp.next();

        //StringBuilder sb = new StringBuilder(str);

        HashSet<String> st1 = new HashSet<>();
        int i =0;
        while((i+k)<str1.length()){
            int j = i+k;
            String sub = str1.substring(i, j);
            st1.add(sub);
            i++;
        }

        HashSet<String> st2 = new HashSet<>();
        int r =0;
            while((r+k)<str2.length()){
            int j = r+k;
            String sub = str2.substring(r, j);
            st2.add(sub);
            r++;
        }

        Iterator<String> itr = st1.iterator();


        int count = 0;
        while(itr.hasNext()){
          String str = itr.next();
          System.out.println("Ele is:"+str);
          if(st2.contains(str)){
              count++;
          }
        }

        System.out.println("The count of the common subtring of length  k is:" + count);
    }
}

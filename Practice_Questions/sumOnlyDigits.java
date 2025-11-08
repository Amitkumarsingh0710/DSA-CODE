
import java.util.*;
public class sumOnlyDigits{
    public  static  void  main(String[] args){
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = inp.nextLine();

        ArrayList<String> num = new ArrayList<>();
        //StringBuilder sb = new StringBuilder("");
        String sb = "";
        int i = 0;
        while(i<str.length()){
            while(i<str.length() && Character.isDigit(str.charAt(i))){
                 sb+=str.charAt(i);
                 i++;
                }
            if(!sb.equals("")){
                num.add(sb);
                //sb = new StringBuilder("");
                sb = "";
              }
              i++;
        }

        int ans = 0; 
        for(String ele : num){
            int  val = Integer.parseInt(ele);
            ans += val;
        }

        if(ans == 0){
           System.out.println("Nothing");
           System.exit(0);
        }
        System.out.println("Sum is: "+ans);
        // int  test = Integer.parseInt("007"); 
        // System.out.println(test);
    }
}
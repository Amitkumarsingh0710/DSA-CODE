import java.util.*;
import java.util.regex.*;
public class DuplicateWords{
    public  static void main(String[] args){
        String str = "I love Love playing cricket Cricket with friends";
        //Pattern p = Pattern.compile("\\b([A-Za-z]+)\\s([A-Za-z]+)\\b");
         Pattern p = Pattern.compile("\\b([A-Za-z]+)\\b\\s+\\1\\b",Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(str);

        HashSet<String> st = new HashSet<>();
        while(m.find()){
             if(!st.contains(m.group(1))){
                System.out.println(m.group(1));
                    st.add(m.group(1));
             }
            //  if(!st.contains(m.group(2))){
            //     System.out.println(m.group(2));
            //     st.add(m.group(2));
            //  }
        }

        Iterator<String> it = st.iterator();

        while(it.hasNext()){
            String ele = it.next();
            System.out.println("Ele is: "+ele); 
        }

    }
}
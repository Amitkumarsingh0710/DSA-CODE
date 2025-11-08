
import java.util.ArrayList;

public class Prefix_Match{
    public static void main(String[] args){
        ArrayList<String> ans = new ArrayList<>();

        String names[] = {"Jackson","Jacques","Jack","Jackma"} ;

        String query = "Jack";

        boolean flag = true;

        for(int i=0;i<names.length;i++){
            if(!query.equalsIgnoreCase(names[i]) && names[i].length() > query.length()){
                String newStr = names[i].toLowerCase();
                String comp = query.toLowerCase();
                for(int r=0;r<comp.length();r++){
                   if(comp.charAt(r)!=newStr.charAt(r)){
                           flag = false;
                           break;
                   }
                }
                if(flag){
                    System.out.println("New str :"+ names[i]);
                      ans.add(newStr);
                } 
                 flag = true;
            }
        }

        for( String str : ans){
            System.out.println(str + " ");
        }
    }
}
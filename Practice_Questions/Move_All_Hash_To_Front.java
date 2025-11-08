import java.util.*;
public class Move_All_Hash_To_Front{
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String input = inp.nextLine();
        StringBuilder ans = new StringBuilder("");
        //String str = "XYVF";
        //sb.replace(2,5,str);
        //System.out.println("New updated string is: "+sb);
        int i =0 ;
        int cntHash = 0;
        int n = input.length();

        while (i<n) { 
            if(input.charAt(i) == '#'){
                cntHash ++;
            }
            i++;
        }

        while (cntHash >0) { 
            ans.append('#');
            --cntHash;
        }

        // while (i<n &&  j<n) { 
        //     if(sb.charAt(j) == '#'){
        //         String word = sb.substring(i,j);
        //         sb.setCharAt(i, '#');
        //         sb.replace(i+1, j+1, word);
        //         i = j+1;  
        //     }
        //     j++;
        // }

        int r =0 , q = 0;

        while(r<n && q<n){
            if(input.charAt(q)== '#'){
               String  word = input.substring(r,q);
               ans.append(word);  
               r = q+1;
            }
            q++;
        }
        
        String word = input.substring(r,q);
        ans.append(word);

        System.out.println("Updated String is : "+ans);
    }
}

// TC :- O(n) + O(no. of hash) + O(n);
// SC:- O(n);
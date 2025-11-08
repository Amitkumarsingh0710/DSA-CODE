import java.util.*;
public class replace_RepeatingCharacters{
    public static void main(String[] args) {
        String str = "PPXXITTTRAAABBBCCDEEFGGYY";

        StringBuilder res = new StringBuilder("");
        char chStr[] = str.toCharArray();
        LinkedHashMap<Character,Integer> mp = new LinkedHashMap<>();
        
        for(char ch : chStr){
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }

        for(Map.Entry<Character,Integer> ele : mp.entrySet()){
            System.out.println("{"+ " key :"+ ele.getKey() + " ," + "Value : " + ele.getValue() + " }" );
            if(ele.getValue() > 1){
               res.append("#");   
            }else{
                res.append(ele.getKey());
            }
        }
        System.out.println("Res is : "+res);

        StringBuilder ans = new StringBuilder("");
        for(int i=0 ;i<res.length();i++){
            if(i<res.length()-1 && res.charAt(i) == res.charAt(i+1)) continue;
            else{ 
                ans.append(res.charAt(i));
            }
        }
        //res+="#";
        System.out.println("The ans is: "+ans);
        
    }
}
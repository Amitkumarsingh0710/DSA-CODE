import java.util.*;
public class Replace_with_nearest_neighbour{
    public static void main(String[] args){
          Scanner inp = new Scanner(System.in);
          System.out.println("Enter the String: ");
          String s = inp.next();
          StringBuilder sb = new StringBuilder(s);
          TreeMap<Character,Integer> mp = new TreeMap<>();
          mp.put('a',1);
          mp.put('e',5);
          mp.put('i',9);
          mp.put('o',15);
          mp.put('u',21);
          int mindiff = Integer.MAX_VALUE;
          char curr ='\0';
          for(int i =0;i<sb.length();i++){
              char ele = sb.charAt(i);
                  if(!mp.containsKey(ele)){
                    for(Map.Entry<Character,Integer> e : mp.entrySet()){
                      int ascii = (int) (ele- (e.getKey()));
                      //System.err.println("ascii value is: "+ascii);
                      int diff = Math.abs(ascii);
                      if(mindiff > diff){
                        curr = e.getKey();
                        //System.out.println("The char is :"+curr);
                        mindiff = diff;
                     }
                }
                sb.setCharAt(i, curr);
                mindiff = Integer.MAX_VALUE;
              }
          }

          System.out.println("The new string is: "+sb);
    }
}
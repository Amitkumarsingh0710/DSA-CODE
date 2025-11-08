import java.util.*;
import java.lang.Math;

public class HashingQuestions {

   public static int majorityEle( ArrayList<Integer> arr){
    int size = arr.size();
    HashMap<Integer,Integer> freq = new HashMap<>();
            for(var e : arr){
            freq.put(e,freq.getOrDefault(e,0)+1);
            }
            for(Map.Entry<Integer,Integer> val : freq.entrySet()){
                int ele = val.getValue() ;
                if(ele > Math.floor(size/3)){
                return val.getKey();
                }
            }
                return -1;
    }


    public static void main(String args[]){
        ArrayList<Integer> arr  = new ArrayList<>(List.of(2,4,5,7,8,9,2,9,2,2,3,4,2,4,2));
        System.out.println(arr.size());
        System.out.println(arr);
        int ans = majorityEle(arr);
        if(ans ==-1){
            System.out.println("Element doesn't exists");
        }
        else{
            System.out.println("Element exists which is: " +ans);
        }
    }

}

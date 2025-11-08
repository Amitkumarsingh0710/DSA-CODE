
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class checkEqualArrays {

    public static boolean  checkArray(ArrayList<Integer> list1,ArrayList<Integer> list2){

         HashMap<Integer,Integer> mp1 = new HashMap<>();

         HashMap<Integer,Integer> mp2 = new HashMap<>();

         //Counting freq of the ele present in list1
         for (Integer ele : list1) {
             mp1.put(ele,mp1.getOrDefault(ele,0)+1);      
            }

            //Counting freq of the ele present in list2
         for (Integer ele : list2) {
             mp2.put(ele,mp2.getOrDefault(ele,0)+1);      
            }

            //Comparision------>
        for(Integer ele : list1){
           if(mp1.get(ele) != mp2.get(ele)){
             return false;
           }
        }
        return true;
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> arr1 = new ArrayList<>(List.of(1,2,3,2,3,5));
        ArrayList<Integer> arr2 = new ArrayList<>(List.of(2,5,3,3,1,2));
        boolean res = checkArray(arr1,arr2);

        System.out.println("Result is: "+res);
    }
}


import java.util.HashMap;

public class Hour_Time_Format {
    public static void main(String[] args) {

        int arr[] = {0,1,2,1};
        
        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int i =0;i<arr.length;i++){
            int ele = arr[i];
            mp.put(ele,mp.getOrDefault(ele,0)+1);
        }

        StringBuilder ans = new StringBuilder("");

        if(mp.get(0)==4) ans.append("Nothing");

        else if(mp.containsKey(2)){
            // first digit --->
             ans.append("2");
             mp.put(2,mp.get(2)-1);
             if(mp.get(2) == 0) mp.remove(2);
             
             // second digit ----->
             for(int i=3;i>=0;i--){
                if(mp.containsKey(i)){
                    ans.append(i);
                    mp.put(i,mp.get(i)-1);
                    if(mp.get(i) == 0) mp.remove(i);
                    break;
                }
             }

             // third digit------->
             for(int i=5;i>=0;i--){
                if(mp.containsKey(i)){
                    ans.append(":");
                    ans.append(i);
                    mp.put(i,mp.get(i)-1);
                    if(mp.get(i) == 0) mp.remove(i);
                    break;
                }
             }

             //fourth digit ------>
             for(int i=9;i>=0;i--){
                if(mp.containsKey(i)){
                    ans.append(i);
                    mp.put(i,mp.get(i)-1);
                    if(mp.get(i) == 0) mp.remove(i);
                    break;
                }
             }
        }

        else if(mp.containsKey(1)){
            // first digit --->
             ans.append("1");
             mp.put(1,mp.get(1)-1);
             if(mp.get(1) == 0) mp.remove(1);
             
             // second digit ----->
             for(int i=9;i>=0;i--){
                if(mp.containsKey(i)){
                    ans.append(i);
                    mp.put(i,mp.get(i)-1);
                    if(mp.get(i) == 0) mp.remove(i);
                    break;
                }
             }

             // third digit------->
             for(int i=5;i>=0;i--){
                if(mp.containsKey(i)){
                    ans.append(":");
                    ans.append(i);
                    mp.put(i,mp.get(i)-1);
                    if(mp.get(i) == 0) mp.remove(i);
                    break;
                }
             }

             //fourth digit ------>
             for(int i=9;i>=0;i--){
                if(mp.containsKey(i)){
                    ans.append(i);
                    mp.put(i,mp.get(i)-1);
                    if(mp.get(i) == 0) mp.remove(i);
                    break;
                }
             }
        }

        else if(mp.containsKey(0)){
            // first digit --->
             ans.append("0");
             mp.put(0,mp.get(0)-1);
             if(mp.get(0) == 0) mp.remove(0);
             
             // second digit ----->
             for(int i=9;i>=0;i--){
                if(mp.containsKey(i)){
                    ans.append(i);
                    mp.put(i,mp.get(i)-1);
                    if(mp.get(i) == 0) mp.remove(i);
                    break;
                }
             }

             // third digit------->
             for(int i=5;i>=0;i--){
                if(mp.containsKey(i)){
                    ans.append(":");
                    ans.append(i);
                    mp.put(i,mp.get(i)-1);
                    if(mp.get(i) == 0) mp.remove(i);
                    break;
                }
             }

             //fourth digit ------>
             for(int i=9;i>=0;i--){
                if(mp.containsKey(i)){
                    ans.append(i);
                    mp.put(i,mp.get(i)-1);
                    if(mp.get(i) == 0) mp.remove(i);
                    break;
                }
             }
        }

        else {
            ans.append("Nothing");
        }

        System.out.println("The largest time  is: "+ ans);
    }
}

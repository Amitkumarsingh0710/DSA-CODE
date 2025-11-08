import java.util.*;

public class String_Game{
    public static int minSumValue(String str,int k){
          HashMap<Character,Integer> mp = new HashMap<>();
        //   for(var ele : str){
        //     mp.put(ele,0);
        //   }

        char[] chars = str.toCharArray();
          for(var ele : chars){
            mp.put(ele,mp.getOrDefault(ele,0)+1);
          }
          for(Map.Entry<Character,Integer> e : mp.entrySet())
          {
             System.out.println("Element is: "+ e.getKey() +"value is: "+e.getValue());
          }
          int maxEle = Integer.MIN_VALUE;
          for(Map.Entry<Character,Integer> e : mp.entrySet()){
             maxEle = Math.max(maxEle,e.getValue());
          } 

          System.out.println("MAXIMUM ELE:"+maxEle);

          HashMap<Integer,Integer> freq = new HashMap<Integer,Integer>();

          for(Map.Entry<Character,Integer> ele : mp.entrySet()){
            int val = ele.getValue();
             freq.put(val,freq.getOrDefault(val,0)+1);
          } 
         
            for(Map.Entry<Integer,Integer> e : freq.entrySet())
          {
             System.out.println("Element is: "+ e.getKey() +"value is: "+e.getValue());
          }

          while(k>0)
          {
              int freqCnt = freq.get(maxEle); 
              int remove = Math.min(freqCnt,k);
              int val = freqCnt - remove;
              freq.replace(maxEle,val);
              freq.put(maxEle-1,freq.getOrDefault(maxEle-1,0)+remove);
              if(freq.get(maxEle)==0)
              {
                freq.remove(maxEle);
              }
              k -=remove;
              if(k>0){
                maxEle--;
              }
          }
          
          int sumValue =0;
          for(Map.Entry<Integer,Integer> val : freq.entrySet()){
            sumValue  += (int)(Math.pow(val.getKey(),2) * val.getValue()); 
          }
          
          return sumValue;
    }
    
    public static void main(String[] args) {
        System.out.println("Enter the String");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println("Enter the number remove of character:");
        int k = sc.nextInt();
        int ans = minSumValue(str,k); 
        System.out.println("Minimum sum is:" +ans);
    }
}
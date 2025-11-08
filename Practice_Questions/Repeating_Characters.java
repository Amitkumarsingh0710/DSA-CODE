
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Repeating_Characters {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the String:");
        String str = inp.nextLine();
        //inp.next();

        if(str.equals("")){
            System.out.println("Invalid Input");
            System.exit(0);
        }

        char chArr[] = str.toCharArray(); 

        HashMap<Character,Integer> mp = new HashMap<>();
        
        char firstRep = '\0';
        char firstNonRep = '\0';
        int indx = -1 ;
        int indx1 = -1; 

        for(char c : chArr){
            mp.put(c,mp.getOrDefault(c, 0)+1);
            System.out.println("Char :"+c);
        }

        for(Map.Entry<Character,Integer> ele : mp.entrySet()){
             System.out.println("key :"+ele.getKey() + "VALUE: "+ ele.getValue());
        }
        // int i = 0;
        // int prevFreq=1;
        // int cnt =0;

        for(char  ele : chArr){
            //if(indx != -1 && indx1 != -1 ) break;

            // if(mp.get(ele)==1 && indx == -1){
            //     firstNonRep = ele;
            //     indx = i;
            //     if(mp.get(ele) >= prevFreq ) prevFreq = mp.get(ele);
            // }

            // if(mp.get(ele) > 1 && indx1 == -1 ){
            //    firstRep = ele;
            //    indx1 = i;
            //    if(mp.get(ele) >= prevFreq ) prevFreq = mp.get(ele);
            // }

            // if(mp.get(ele) == prevFreq && prevFreq > 1){
            //     //prevFreq = mp.get(ele);
            //     System.out.println("The element freq is: "+mp.get(ele)+ "& count is:"+cnt);
            //     ++cnt;
            // }

            if(firstNonRep == '\0' && mp.get(ele) == 1){
                firstNonRep = ele;
            }
            if(firstRep == '\0'  && mp.get(ele) > 1){
                firstRep = ele;
            }
            if(firstNonRep !='\0' && firstRep != '\0') break;

        }

        // if(prevFreq == 1){
        //     System.out.println(chArr[0] + " none");
        // }
        // else if(cnt == str.length()){
        //     System.out.println("none "+ chArr[0]);
        // }
        // else if(firstNonRep == '\0'){
        //     System.out.println("none " + firstRep);
        // }
        // else{
        //     System.out.println(firstNonRep + " "+ firstRep);
        // }

        
        
    }
}

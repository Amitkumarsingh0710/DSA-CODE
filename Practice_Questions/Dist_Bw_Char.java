//import java.util.*;
public class Dist_Bw_Char{
    public static void main(String[] args){
        String type = "dma";
        int n = type.length();
        int sum =0;
        for(int i=0;i<n-1;i++){
            int asciiVal1 = (char)type.charAt(i);
            int asciiVal2 = (char)type.charAt(i+1);
            int val1 = asciiVal1 - 'a'; 
            int val2 = asciiVal2 - 'a';
            
            sum += Math.abs(val1-val2);

            System.out.printf("The val1 is : %d and val2 is : %d \n",val1,val2);
        }
        System.out.println("The result is :" + sum);

    } 
}
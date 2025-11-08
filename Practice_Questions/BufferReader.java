import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class BufferReader {
  public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int val =0;
        ArrayList<Integer> arr = new ArrayList<>();

    try{
        System.out.println("Enter the Value :");
        val = Integer.parseInt(br.readLine());
        System.out.println("Enter the Value of the Array:");
        String input = br.readLine();

        if(input.startsWith("{") && input.endsWith("}")){
            input = input.substring(1,input.length()-1);
        }

        String [] str = input.split(",");
        
        for(String token : str){
            int ele = Integer.parseInt(token);
            arr.add(ele);
        }
    } catch (Exception e) {
        // TODO: handle exception
        System.out.println("Execption ocurred! :"+ e.getMessage());
    }
    
    System.out.println("The value is :"+ val);

    for(Integer it : arr){
            System.err.print(" "+ it);
        }
    }
}

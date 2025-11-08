
import java.util.*;

public class Array_Input {
    public static void main(String[] args) {
        
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the input Array:");
        String  input = inp.nextLine();

        if(input.startsWith("{") && input.endsWith("}")){
            input = input.substring(1,input.length()-1);
        }

        String [] str = input.split(",");
        ArrayList<Integer> arr = new ArrayList<>();

        for(String token : str){
            int ele = Integer.parseInt(token);
            arr.add(ele);
        }

        for(Integer it : arr){
            System.err.print(" "+ it);
        }
    }
}

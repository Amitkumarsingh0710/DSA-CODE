import java.util.*;
public class Try_Catch{
    public static void main(String args[]){
       Scanner input = new Scanner(System.in);
       int []arr = new int[4];
       System.err.println("Enter the first number:");
       int num1 = input.nextInt();
       System.err.println("Enter the Second number:");
       int num2 = input.nextInt();  
       try{
        //   System.out.println("accessing index out of bound:"+arr[6]);
          System.out.println("The division of the two number is:"+num1/num2);
       }
       catch(ArithmeticException excp)
       {
         System.out.println("Divided by zero exception");
        } 
    //    catch(ArrayIndexOutOfBoundsException exc)
    //    {
    //       System.out.println("Index you are asking for is invalid");
    //    } 
       catch(Throwable th)
       {
         System.out.println("Some ERxception occured!");
       }    
    }
}
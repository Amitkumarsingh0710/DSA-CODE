import java.util.*;
public class Buzz
{
    public static void main(String[] args)
    {
        System.out.println("Enter the Number:");
        Scanner sc =  new Scanner(System.in);
        int num = sc.nextInt();
        int rem = num/10;
        if((rem==7) || (num%7==0))
        {
            System.out.println("The given  number is buzz number");
        }
        else{
              System.out.println("The given  number is not a buzz number");
        }
    }
} 


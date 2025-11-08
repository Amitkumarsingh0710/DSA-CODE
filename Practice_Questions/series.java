import java.util.*;
public class  series
{
    public static void main(String[] args)
    {
        // System.out.println("Enter the Number of :");
        // Scanner sc =  new Scanner(System.in);
         double sum = 0.0;
         int num = 0;
         int deno = 1;
        for(int i=0;i<10;i++)
        { 
            num=0;
            deno=1;
           for(int j=1;j<=(i+1);j++)
           {
              num += j;
           }
           for(int k=1;k<=(i+1);k++)
           {
              deno *= k;
           }

           sum += (double)(num/deno);
        }
        System.out.println("Sum of the series is :%.2f "+sum);
    }
} 
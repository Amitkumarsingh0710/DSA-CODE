import java.util.*;
public class Pattern1
{
    public static void main(String[] args)
    {
        int num = 1;
        int num2 =2;

        //first half---------->
        for(int i =0;i<=4;i++)
        {
            if(num<=3){
            for(int j=0;j<i;j++)
            {
                System.out.print(" ");
            }
            for(int k =i;k<=4;k++)
            {
                System.out.print(i+1);
            }
            System.out.print("\n");
            num++;
         }           
        }
        //second half---------->
        for(int i=3 ; i<=4;i++)
        {
            if(num2>0){
            
            for(int j=0;j<i;j++)
            {
                System.out.print(" ");
            }for(int k =i;k<=4;k++)
            {
                System.out.print(num2);
            }
            System.out.print("\n");
            num2--;
        }
    }
    }
} 
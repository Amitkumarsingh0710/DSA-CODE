import java.util.Scanner;

public class Krishnamurthy_num {
    public static void main(String args[])
    {
        System.out.println("Enter the number:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int n = num;
        int fact =1;
        int sum =0;
        while(n>0)
        {
            fact=1;
            int rem = n%10;
            if(rem==0)
            {
               fact *=1;
            }
            else{
             for(int i=1;i<=rem;i++)
             {
                 fact *= i;
                 
              }
              System.out.println("factorial is:"+fact);
            }
            sum +=fact;
            n = n/10;
        }

        if(sum == num)
        {
            System.out.println("It is a Krishnamurthy Number");
        }
        else{
            System.out.println("It is not a Krishnamurthy Number");
        }
    }
}

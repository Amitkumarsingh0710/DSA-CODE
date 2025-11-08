import java.util.Scanner;

public class Trimorphic_num {
    public static void main(String args[])
    {
        System.out.println("Enter the number:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean flag = false;
        int i=1 ;
        int sqrNo = num * num*num;
        System.out.println(sqrNo);
        while(i<4)
        {
            int rem = sqrNo%10;
            int rem1 = num%10;
            if(rem == rem1)
            {
                System.out.println(rem);
                System.out.println(rem1);
                flag = true ;
            }
            else{
                break;
            }
            sqrNo = sqrNo/10;
            num = num/10;
            i++;
        }
        if(flag==true)
        {
            System.out.println("The number is Trimorphic");
        }
        else{
            System.out.println("The number is not Trimorphic");
        }
    }
}

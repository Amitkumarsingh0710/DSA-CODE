import java.util.*;
public class GCD
{
    public static void main(String[] args)
    {
        System.out.println("Enter the first Number smaller than the second number:");
        Scanner sc =  new Scanner(System.in);
        int n1 = sc.nextInt();
        System.out.println("Enter the Second Number:");
        int n2 = sc.nextInt();
        int div = n1;
        int dvd = n2;
        int rem =( dvd % div);
        while(rem>0)
        {
            dvd = div;
            div = rem ;
            rem = (dvd % div);
        }
        System.out.println("The GCD of the number is:"+div);
    }
} 
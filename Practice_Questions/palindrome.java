import java.util.*;
import java.lang.Math ;
public class palindrome
{
    public static boolean checkPalindrome(int n)
    {
        int num = n;
        int rem = 0;
        int rev = 0;
        while(num>0){
            rem = num%10;
            rev = rev*10 + rem; 
            num = num/10;
        }
        if(n == rev){
            return true;
        }
        else{
            return false;
        }
    }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int m;
		int n;
		System.out.print("Enter the number m");
		m = sc.nextInt();
		System.out.print("Enter the number n");
		n = sc.nextInt();
		int i = m;
		while(i<n)
		{
		  if(checkPalindrome(i)){
		      System.out.println(i);
		  }
		  i++;
		}
	}
}

import java.util.*;
import java.lang.Math ;
public class Niven
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		System.out.print("Enter the no.:");
		num = sc.nextInt();
		int n = num; 
	    int rem = 0;
		int sum =0;
		while(n>0)
		{
		    rem = n%10;
		    sum += n;
		    n = n/10;
		}
		if(num%sum ==0){
		    	System.out.print("The number is a Niven Number");
		}
		else{
		    System.out.print("The number is not a Niven Number");
		}
	}
}
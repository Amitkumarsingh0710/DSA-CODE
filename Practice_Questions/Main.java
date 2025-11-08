/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
import java.lang.Math ;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		System.out.print("Enter the number");
		num = sc.nextInt();
		int n = num; 
		int rem = 0;
		int sum =0;
		while(n>0)
		{
		  
		    sum += Math.pow(n%10,3);
		    n = n/10;
		}
		if(num == sum){
		    	System.out.print("The number is a Armstrong Number");
		}
		else{
		    System.out.print("The number is not a Armstrong Number");
		}
	}
}

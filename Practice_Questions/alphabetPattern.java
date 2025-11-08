import java.util.*;
import java.lang.Math ;
public class alphabetPattern
{
	public static void main(String[] args) {
	  int num =0;
	  for(int i =0;i<4;i++)
	  {
	      for(int j =0;j<=i;j++)
	      {
	          System.out.print((char)(65+num));
	          num++;
	      }
	      System.out.println();
	  }
	}
}

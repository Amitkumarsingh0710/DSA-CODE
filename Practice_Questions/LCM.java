import java.util.*;
import java.lang.Math;
public class LCM{
    public static void main(String[] args) {
            int n1 = 90;
            int n2 = 135;
            int ans = 0;
            for(int i = Math.max(n1,n2); ;i++)
            {
              if(i%n1==0 && i%n2==0 )
              {
                 ans = i;
                 break;
              }
            }
            System.out.println("The LCM of two numbers :"+ ans);
        }
    }

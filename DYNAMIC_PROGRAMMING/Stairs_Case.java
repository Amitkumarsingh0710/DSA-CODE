
import java.util.ArrayList;
import java.util.Scanner;

public class Stairs_Case {
    public static int calStairs(int indx , int size,ArrayList<Integer> dp){
          if(indx >size) return 0;
          if(indx == size) return 1;
          if(dp.get(indx) != -1){
             return dp.get(indx);
          }
          int ways = calStairs(indx+1, size, dp) +  calStairs(indx+2, size, dp);
          dp.set(indx , ways);
          return ways;
    }
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the Number of Stairs:");
        int n = inp.nextInt();
        ArrayList<Integer> arr = new ArrayList<>(n) ;
        for(int i =0;i<n ;i++){
            arr.add(-1);
        }
        int ans = calStairs(0,n,arr);
        System.out.println("Ans is :"+ans);
    }
}

import java.util.*;
public class HourglassUsingNumber{
    public static void main(String [] args){
        Scanner inp = new Scanner(System.in);
        int arr[][] = new int[6][6];

        System.out.println("Enter the elements of the array:");
        for(int i =0;i<6;i++){
            for(int j =0;j<6;j++){
                arr[i][j] = inp.nextInt();
            }
        }

        int sum = 0; 
        int maxSum = Integer.MIN_VALUE;
            for(int i =0;i<=3;i++){
              for(int j=0;j<=3;j++){
                sum= 0;
                sum += arr[i][j] + arr[i][j+1] + arr[i][j+2] + arr[i+1][j+1] + arr[i+2][j] + arr[i+2][j+1] +arr[i+2][j+2];
                maxSum = Math.max(maxSum , sum);
              }
           }
    
        
        System.out.println("The largest sum of the Hour-Glass is: "+maxSum); 
    }
}
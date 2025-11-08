import java.util.*;
public class Array_2D {
    public static void main(String args[])
    {
       System.out.println("Enter the number of rows:");
       Scanner sc = new Scanner(System.in);
       int row = sc.nextInt();
       System.out.println("Enter the number of columns:");
       int col = sc.nextInt();
       int arr[][] = new int[row][col];
       for(int i=0;i<row;i++)
      {
        for(int j=0;j<col;j++){
            System.out.println("Enter the next element:");
            Scanner scanner = new Scanner(System.in);
            int ele = scanner.nextInt();
            // char ele = scanner.next().charAt(0);
            arr[i][j] = ele;
        }
    }
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.print("\n");
        }
           
        }
       }

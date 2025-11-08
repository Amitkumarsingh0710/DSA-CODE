import java.util.*;
public class Array {
    public static void main(String args[])
    {
        System.out.println("Enter the number of elements:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // int arr[] = new int[n];
        char arr[]  = new char[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the next element:");
            Scanner scanner = new Scanner(System.in);
            // int ele = scanner.nextInt();
            char ele = scanner.next().charAt(0);
            arr[i] = ele;
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i] + "\t");
        }
    } 
}

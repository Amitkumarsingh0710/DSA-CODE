import java.util.*;

public class ReverseArray {
    public static void ReverseArr(ArrayList<Integer> arr,int s,int e)
    {
         int i = s;
         int j = e;
         while(i<j)
         {
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--; 
         }
    }

    // public static void RotateArr()
    // {

    // }
    public static void main(String[] args) {
        int k =2;
        ArrayList<Integer> arr = new ArrayList<>(List.of(23,45,89,1,2));
        int n = arr.size();
        ReverseArr(arr,0,n-1);
        ReverseArr(arr,0,k-1);
        ReverseArr(arr,k,n-1);
        for(var e : arr)
        {
            System.out.println(e);
        }
    }
}



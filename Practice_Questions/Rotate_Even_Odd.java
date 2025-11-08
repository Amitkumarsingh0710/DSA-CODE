import java.util.*;

public class Rotate_Even_Odd {

    public static void ReverseArr(ArrayList<Integer> arr,int s,int e){
         System.out.println("Inside Rverse:"+arr);
         int i = s;
         int j = e;
         while(i<=j)
         {
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--; 
         }
    }

    public static void rightRotate(ArrayList<Integer> arr2){
        int n = arr2.size();
        int k =1;
       ReverseArr(arr2,0,k-1);
       ReverseArr(arr2,k,n-1);
       ReverseArr(arr2,0,n-1);
       System.out.println(arr2);
    }
    
    public static void leftRotate(ArrayList<Integer> arr1){
        int n = arr1.size();
        System.out.println("Size of n is:"+n);
        int k=1;
       ReverseArr(arr1,0,n-1);
       ReverseArr(arr1,0,k-1);
       ReverseArr(arr1,k,n-1);
       System.out.println(arr1);
    }

    public static void main(String[] args) {
        // int [] arr = {1,2,3,4,5,6};
        int [] arr = {1,2,3,4,5,6,7};
        int n = arr.length;
        //Left
        ArrayList<Integer> arr1 =new ArrayList<>();
        //Right
        ArrayList<Integer> arr2 =new ArrayList<>();
        for(int i=0;i<n;i +=2)
        {
           arr1.add(arr[i]);
        } 
        for(int i=1;i<n;i+=2)
        {
            arr2.add(arr[i]);
        }
        if(n%2 ==0)
        {
            //Left Rotation------->
        System.out.println(arr1);
           leftRotate(arr1);
           int indx1 = 0;
           for(int i=0;i<n;i+=2)
           {
              arr[i] = arr1.get(indx1);
              indx1++;
           }
           System.out.println(arr1);
        }
        else{
            //Right Rotation--------->
            System.out.println(arr2);
            rightRotate(arr2);
            int indx2 = 0;
            for(int i=1;i<n;i+=2)
           {
              arr[i] = arr2.get(indx2);
              indx2++;
           }
        }

        //final Output--------->
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+"  ");
        }
        
    }
}

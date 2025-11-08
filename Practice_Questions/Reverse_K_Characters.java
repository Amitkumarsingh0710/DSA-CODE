import java.util.*;
public class Reverse_K_Characters {

    public static void reversePart(char[] arr,int st,int ed){
        while(st<=ed){
          char temp = arr[st];
          arr[st] = arr[ed];
          arr[ed] = temp;
          st++;
          ed--;
        }
    }

    public static void main(String[] args) {
         Scanner inp = new Scanner(System.in);
         System.out.println("Enter the String:");
         String str = inp.nextLine();

        System.out.println("Enter the value of r:");
        int r = inp.nextInt();
        // System.out.println(str.charAt(str.length())); // index out of bound error

        int n = str.length();
        int i = 0,j = 0;
       

        char[] arr = str.toCharArray();
        while(i+(r-1)<n){
           if(i+(2*r-1)<n){
                  j= i+(2*r-1);
                  reversePart(arr,i,i+(r-1));
           }
           else{
             j = arr.length-1 ;
             reversePart(arr,i,i+(r-1));
           }
           i = j+1;
        } 

        for(char ch : arr){
            System.out.print(ch+" ");
        }
    }
}

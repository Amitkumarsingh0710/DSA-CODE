
import java.util.Scanner;


public class BuildingHeightSum {
    public static int sumHeights(int heig[] ,int size ,int pos){
        int sum = 0;
          for(int i =0;i<size;i++){
               if((i-pos)<0){
                  if(heig[i] > heig[i+pos]){
                    sum += heig[i];
                  }
               }
               else if((i+pos)> size-1){
                  if(heig[i] > heig[i-pos]){
                     sum +=heig[i];
                  }
               }
               else if((i-pos)>=0 && (i+pos)<size && heig[i]> heig[i-pos] && heig[i] > heig[i+pos]){
                     sum +=heig[i];
               }
          }     
          return sum;
    }
     public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = inp.nextInt();

        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            System.out.println("Enter the elements of the array:");
            arr[i]  = inp.nextInt();
        } 

        System.out.println("Enter the position:");
        int d = inp.nextInt();
        
        int res = sumHeights(arr,n,d);
        System.out.println("The result is:" + res);
    }
}

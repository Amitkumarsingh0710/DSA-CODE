import java.util.*;
public class SortNamesUsingSelectionSort {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = inp.nextInt();
        String names[] = new String[n];
        
        System.out.print("Enter the names:");
        for(int i=0;i<names.length;i++){
            names[i] = inp.next();
        }

        System.out.println("------------------Elements before Sorting");
        for(String ele : names){
           System.out.println(" "+ele);
        }

        for(int i =0 ;i<names.length;i++){
            String minEle= names[i];
            int minIndx = i;
            for(int j =i+1;j<names.length;j++){
                System.out.println("Compare To :"+ names[j].compareToIgnoreCase("Sujay"));
                if(names[j].compareToIgnoreCase(minEle) < 0){
                    minEle = names[j];
                    minIndx = j;
                }
            }
             String temp = names[i];
             names[i] = names[minIndx];
             names[minIndx] = temp;
        }    
        
      
        System.out.println("------------------Elements after Sorting");
        for(String ele : names ){
            System.out.println(" "+ele);
        }
    }
}

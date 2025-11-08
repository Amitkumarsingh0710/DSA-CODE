
import java.util.*;
public class Diagonal_Traversal {
    public static void traversal(int[][] arr ,int row ,int col){
        HashMap<Integer,ArrayList<Integer>> mp = new HashMap<>();

        for(int i =0 ;i<row;i++){
           for(int j=0;j<col;j++){
             if(!mp.containsKey(i+j)){
                  mp.put((i+j),new ArrayList<>());
             }
                mp.get(i+j).add(arr[i][j]);
           }
        }

        for(Map.Entry<Integer,ArrayList<Integer>>  ele : mp.entrySet()){
            if(ele.getKey() % 2 ==0){
                 //System.out.println(ele.getValue());

                 Collections.reverse(ele.getValue());
                 //int[] ans = new int[ele.getValue().size()];
                 for(int val : ele.getValue()){
                      System.out.print(" "+val);
                 } 
            }
            else{
                //System.out.println(ele.getValue());
                for(int val : ele.getValue()){
                      System.out.print(" "+val);
                 } 
            }
        }
    } 
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int m = inp.nextInt(); 
        System.out.println("Enter the number of columns:");
        int n = inp.nextInt();
        int mat[][] = new int[m][n];
         System.out.println("Enter the elements of the array:");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                //System.out.println("Enter the elements of the array:");
                mat[i][j] = inp.nextInt();
            }
        }
        traversal(mat,m,n);
    }
}

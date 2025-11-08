import java.util.*;
public class Triangle_Path_MinSum{
    public static int minSumPath(ArrayList<ArrayList<Integer>> grid,int i ,int j,ArrayList<ArrayList<Integer>> dp){
        if(grid.size() == 1) return grid.get(i).get(j);
        if( i == grid.size()-1 && j < grid.get(grid.size()-1).size()){
              return grid.get(i).get(j);
        }
        
        if(i > grid.size()-1 && j > grid.get(grid.size()-1).size()){
            return Integer.MAX_VALUE;
        }

        if(dp.get(i).get(j) != Integer.MAX_VALUE) return dp.get(i).get(j);
        int down =0 , diagonal = 0;
        down += minSumPath(grid, i+1, j,dp);
        diagonal += minSumPath(grid, i+1, j+1, dp);
        
        dp.get(i).set(j,Math.min(down,diagonal));
        return dp.get(i).get(j);
    }
    public static void main(String[] args){
        Scanner inp = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        System.out.println("Enter the size of the array");
        int n = inp.nextInt();

        ArrayList<ArrayList<Integer>> dp = new ArrayList<>();

        for(int i =0;i<n;i++){
            arr.add(new ArrayList<>());
        }

        for(int i =0;i<n;i++){
            dp.add(new ArrayList<>());
            for(int j=0;j<i+1;j++){
               dp.get(i).add(Integer.MAX_VALUE);
            }
        }

        for(int i =0;i<n;i++){
            for(int j =0;j<i+1;j++){
                System.out.println("Enter the elements of "+ i + " row:");
                int ele = inp.nextInt();
                arr.get(i).add(ele);
            }
        }

        //Print arrayList----->
        for(int i =0;i<n;i++){
            // for(int j =0;j<i+1;j++){
            //     //System.out.print("Elements of the " +i +" row is:"+arr.get(i).get(j) +" ");
                
            // }
            System.out.println("Elements of the " +i +" row is:"+arr.get(i));
            //System.out.println("\n");
        }
        int ans = minSumPath(arr, 0, 0,dp);
        System.out.println("MIN-PATH-SUM IS:"+ ans);
    }

}
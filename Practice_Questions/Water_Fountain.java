import java.util.*;
public class Water_Fountain{
    public static boolean  possible(int[] water,int[] cost ,int st,int totalCosts) {
        int indx = st;
        int n = water.length;
        while(true){
            indx = (indx+1) % n;
            if(indx == st) break;
            else{
                totalCosts += water[indx] - cost[indx];
                if(totalCosts <0) return false;
            } 
        }
       return true;
    }
    public static void main(String[] args){
        int totalCosts = 0;
        boolean flag = false;
        int water[] = new int[3];
        Scanner inp = new Scanner(System.in);

        System.out.println("Enter the water droplets:");
        for(int i =0 ;i<water.length;i++){
               water[i] = inp.nextInt();
        }

        int cost[] = new int[3]; 
        System.out.println("Enter the costs:"); 
        for(int i =0 ;i<water.length;i++){
               cost[i] = inp.nextInt();
        }

       
        for(int i =0;i<water.length;i++){
            totalCosts += water[i] - cost[i];
            if(totalCosts >=0){
                int st = i;
                if(possible(water,cost,st,totalCosts)==true){
                    flag = true;
                    break;
                }
            }
              totalCosts = 0; 
        }
        if(flag ==  true ) System.out.println("True!");
        else System.out.println("False!");
    }
}
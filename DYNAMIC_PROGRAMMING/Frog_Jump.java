public class Frog_Jump{
    public static int calJump(int[] arr,int indx , int energy,int n){
           if(indx == n-1) return energy;
       
           int l = Integer.MAX_VALUE;
           if(indx+1 < n){
             energy += Math.abs(arr[indx+1] - arr[indx]);
             l = calJump(arr,indx+1,energy,n);
             energy -= Math.abs (arr[indx+1] - arr[indx]);
           }
          
           int r = Integer.MAX_VALUE;
           if(indx+2 < n){
                energy += Math.abs(arr[indx+2] - arr[indx]);
                r = calJump(arr,indx+2,energy,n);
           }
           
           return Math.min(l,r);
    }
    public static void main(String[] args){
        int arr[] = {30,10,60,10,60,50};
        int n = arr.length;
        int energy = 0;
        int ans = calJump(arr,0,energy,n);
        System.out.println("Ans is : "+ans);
    }
}
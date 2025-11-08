public class ReduceToZero {
    public static void main(String[] args) {
        //GCD(GREATEST COMMON DIVISOR) ------->
        int  X = 12, Y=36;
        while(true){
           if(X<Y){
             int temp = X;
             X=Y;
             Y = temp;
           }
           else if(Y==0){
               System.out.println("The Value of X is: "+ X);
               System.exit(0);
           }
           else{
             int T = X-Y;
             X=Y;
             Y=T;
           }
        }
    }
}

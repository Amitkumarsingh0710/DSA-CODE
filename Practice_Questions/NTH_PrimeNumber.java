
import java.util.Scanner;

public class NTH_PrimeNumber {
    
    public static boolean  primeNo(int n){
      if(n < 2) return false;
        boolean flag = true;
        for(int i=2 ;i<n;i++){
          if(n%i==0){
            flag =false;
             break;
          }
        }

        if(flag == true) return true;
        else return false;
    }

    public static int nthPrimeNumber(int n1 , int n2){
        int firstPrime = 0;
        int secondPrime = 0;
        int i = 2;
        int cnt = 0;
         while (true) { 
              if(primeNo(i) == true){
                 cnt++;
                 if(cnt == n1){
                   firstPrime = i;
                 }
                if(cnt == n2 ){
                  secondPrime = i;
                 }
              }
            
              if(firstPrime !=0 && secondPrime !=0 ) break;
          
              i++;
         }
         System.out.println("first: "+firstPrime +" Second: "+secondPrime);
         int prod = firstPrime*secondPrime;
         return  (prod-1);
        }

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the n1^th number:");
        int n1 = inp.nextInt();
        System.out.println("Enter the n2^th number:");
        int n2 = inp.nextInt();
        int res = nthPrimeNumber(n1,n2);
        System.out.println("There product is: "+res);
    }
}

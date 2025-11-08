import java.util.*;
public  class ModulusCalculation{
    public static void main(String[] args){
          Scanner inp = new Scanner(System.in);
          System.out.println("Enter the number: ");
          int val = inp.nextInt();
          System.out.println("Enter the value of k:");
          int k = inp.nextInt();
          int mod = ((val % k)+k) % k;
          System.out.println("The mod value is: "+mod) ;
    }
}
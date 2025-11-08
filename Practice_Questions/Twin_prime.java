import java.util.Scanner;
import java.lang.Math;

public class Twin_prime {
    public static void main(String[] args){
        boolean flag = true;
        boolean flag1 = true;
        System.out.println("Enter the first number:");
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        System.out.println("Enter the Second number:");
        int n2 = sc.nextInt();
        for(int i=2;i<Math.sqrt(n1);i++){
             if(n1%i==0){
                flag = false;
                break;
             }
        }

        for(int i=2;i<Math.sqrt(n2);i++){
             if(n2%i==0){
                flag1 = false;
                break;
             }
        }
        if(flag && flag1 && (n2-n1==2)){
            System.out.println("Twin prime");
        } else {
            System.out.println("Not a twin prime");
        }

    }
}

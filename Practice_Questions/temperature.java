import java.util.*;
public class temperature {
    public static void main(String[] args) {
        double c=0,f=0;
        int t=0;
        Scanner in = new Scanner (System.in);
        System.out.println("1.fehrenheit scale\n2 Celcius scale");
         System.out.println("Eneter you choice");
         t =in.nextInt();
         switch(t){
            case 1 :
            System.out.println(" enter the temperature in celcius scale"); 
            c = in.nextDouble();
            f = ((9*c/5)+32);
            System.out.println(" Temperature in Fahrenheit scale :"+f);
            break;
            case 2 :
            System.out.println("enter the temperaturein Fahrenheit");
            f = in.nextDouble();
            c = (5*(f-32)/9);
            System.out.println(" Temperature in Celcius scale:"+c);
            break;
            default:
            System.out.println(" Wrong choice");
         }
    }
    
}

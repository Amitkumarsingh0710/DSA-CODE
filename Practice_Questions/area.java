import java.util.*;
public class area
{
    public static void main(String[] args) {
        {
            Scanner ob  = new Scanner (System.in);
            int a = 0;
            System.out.println("Enter your choice to find the area of :1. Rectangle 2.square 3.circle:");
            a=ob.nextInt();
             switch(a) {
                case 1 :
                System.out.println("Enter the length of the rectangle:");
                double l = ob.nextDouble();
                System.out.println("Enter the breadth of the rectangle:");
                double b =ob.nextDouble();
                double area = l*b;
                System.out.println("Area of the rectangle:"+ area);
                break;
                case 2 :
                System.out.println("Enter the side of the Square:");
                 double s =ob.nextDouble();
                 double ar = s*s;
                 System.out.println("Area of the Square:" +ar);
                 break;
                 case 3 :
                 System.out.println("Enterthe radius of the circle:");
                 double r =ob.nextDouble();
                 double are = (( 3.14)*r*r);
                 System.out.println("Area of the circle:"+are);
                 break;
                 default:
                 System.out.println("Wrong choice"); 
            }
        }
    }
}
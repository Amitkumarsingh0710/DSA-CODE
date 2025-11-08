import java.util.*;
public class Volume{


    public static void main(String[] args)
    {
        double volCone = 0.0;
        // double volSphere=0.0;
        // double volCylinder = 0.0;
        System.out.println("Enter the radius :");
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        System.out.println("Enter the height :");
        double h = sc.nextDouble();
        // volSphere = ((4.0/3.0)*3.14*(r*r*r));
        // volCylinder = (3.14*(r*r)*h);
        volCone = ((3.14*(r*r)*h)/3);
        // System.out.println("Volume of the sphere:"+volSphere);
        // System.out.println("Voulume of the Cylinder:%.2f\n"+volCylinder);
        System.out.println("Volume of the Cone:%.2f\n"+ volCone);
        
    }
}
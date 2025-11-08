import java.util.*;

public class SI {
  public static void main(String[] args) {
    Scanner simran = new Scanner(System.in);
    double p = 0, r = 0, t = 0, si = 0, amt = 0;
    System.out.println("Enter the principal,rate,time");
    p = simran.nextDouble();
    r = simran.nextDouble();
    t = simran.nextDouble();
    si = (p * r * t) / 100;
    amt = (p + si);

    System.out.println("Simple interests:" + si);
    System.out.println("Amount:" + amt);

  }
}

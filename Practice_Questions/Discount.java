import java.util.Scanner;
class Discount {
    public static void main(String[] args) {
        double discountedPrice = 0.0;
        System.out.println("Enter your Name:");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println("Enter the Number");
        double price = sc.nextDouble();
        if(price==2000){
            discountedPrice = price - (price * 2.5 / 100);
            System.out.println("Name of the customer: " + name + " and the discounted price is: " + discountedPrice);
        }
        else if(price >=2001 && price <= 4000) {
             discountedPrice = price - (price * 4 / 100);
             System.out.println("Name of the customer: " + name + " and the discounted price is: " + discountedPrice);
        }
        else if(price >= 4001 && price <= 7000){
            discountedPrice = price - (price * 7 / 100);
            System.out.println("Name of the customer: " + name + " and the discounted price is: " + discountedPrice);
        }
        else{
            discountedPrice = price - (price * 10 / 100);
            System.out.println("Name of the customer: " + name + " and the discounted price is: " + discountedPrice);
        }
    }
 }

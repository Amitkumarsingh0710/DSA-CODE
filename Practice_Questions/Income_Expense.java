import java.util.*;


public class Income_Expense{
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the total expenses:");
        int totalIncome = inp.nextInt();
        LinkedHashMap<String,Integer> mp = new LinkedHashMap<>();
        
        int totalExpense = 0;
        String  exit= "done";
        while(true){
            System.out.println("Enter the item:");
            String item = inp.next();  
            System.out.println("Enter the price of the item :");
            int price = inp.nextInt();
            if(item.equals(exit)){
                break;
            }  
            totalExpense += price;
            mp.put(item,price);
        }

        System.out.println("Total Income is:"+ totalIncome);
        System.out.println("Total Expense is:"+ totalExpense );
        System.out.println("Total Savings is: "+(totalIncome-totalExpense));

        for(Map.Entry<String,Integer> ele : mp.entrySet()){
            System.out.println(ele.getKey());
            System.out.println(ele.getValue());
        }
    }
}
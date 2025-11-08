import java.util.*;

public class Cinema_Details {
    public static class Cinema{
        String movieName;
        String screenNumber;
        int noOfTickets;
        String mobileNumber;
        String time;
        String  modeOfPayment;

    public Cinema(String movieName,String screenNumber,int noOfTickets,String mobileNumber,String time,String modeOfPayment){
            this.movieName = movieName;
            this.screenNumber = screenNumber;
            this.noOfTickets = noOfTickets;
            this.mobileNumber = mobileNumber;
            this.time = time;
            this.modeOfPayment = modeOfPayment;
        }
    
    public static int calTicketCost(String screenNum ,int numOfTickets){
        if(numOfTickets <=0) return 0;
        else{
            int price = 0;
         switch (screenNum) {
            case "S1":
                price = 280; 
                break;
            case "S2":
                price = 250; 
                break;
            case "S3":
                price = 520; 
                break;
            case "S4":
                price = 400; 
                break;
                
            case "S5":
                price = 180; 
                break;
            default:
                price=0;
                break;
         }
         int convenienceCharge = 35;
         int costOfTickets = (numOfTickets * price) + convenienceCharge ;
         return costOfTickets;
        }
         
        }
     
    public static String generateTicketID(String movieName,String screenNum,int numOfTickets){
         String ans ="";
         for(int i=0;i<movieName.length();i++) {
            char ch = movieName.charAt(i); 
            System.out.println("Character is:"+ch);
            if(ans.length()==2){
                break;
              }
             if(ch !='a' && ch !='e' && ch!='i' && ch !='o' && ch!='u'){
                  ans += ch;
             }
              
            }
            ans += screenNum;
            String noftickets  = String.valueOf(numOfTickets); 
            ans +="N"+noftickets ;
            return ans;
         }
         
    }


    public static void main(String[] args) {
        System.out.println("Enter The Movie Details");
        Scanner  sc = new Scanner(System.in);
        String movie = sc.nextLine();
        String [] arr = movie.split(":");
        for(var val : arr)
        {
            System.out.print(val +"\t");
        }
        int numOfTickets = Integer.parseInt(arr[2]);
        Cinema cn = new Cinema(arr[0],arr[1],numOfTickets,arr[3],arr[4],arr[5]);
        System.out.println("Movie Name is:"+cn.movieName + " No of Tickets :"+cn.noOfTickets + "  Seat Number:"+cn.screenNumber);
        int cost = cn.calTicketCost(cn.screenNumber,cn.noOfTickets);
        System.out.println("The Cost of the Ticket is:"+cost);
        String TicketID = cn.generateTicketID(cn.movieName,cn.screenNumber,cn.noOfTickets);
        System.out.println("Ticket_ID: "+  TicketID );
    }
}

import java.util.*;

public class TicketDetails {
    public static class TicketInfo{
        String name;
        int noOfTicket;
        String coach;
        long mobileNumber;
        String insurance;

        public TicketInfo(String name,int noOfTicket,String coach , long mobileNumber,String insurance ){
            this.name = name;
            this.noOfTicket = noOfTicket;
            this.coach = coach;
            this.mobileNumber = mobileNumber;
            this.insurance = insurance;
        }

        public double calCosts(String coach,int noOfTickets)
        {
            int cost = 0;
            double gst = 0.0;
            double serviceChrg = 0.0;
            String coachType = coach.toLowerCase();
            switch (coachType) {
                case "first-ac":
                     cost = 2200;
                     gst = 5;
                     serviceChrg = 4.5;
                    break;
                case "second-ac":
                     cost=1700;
                     gst=5;
                     serviceChrg = 4.5;
                     break;
                case  "third-ac":
                     cost = 1200;
                     gst = 4;
                     serviceChrg = 4.5;
                     break;
                case  "sleeper":
                     cost = 520;
                     gst = 2;
                     serviceChrg = 4.5;
                     break;          
                default:
                    // cost = 200;
                    // gst = 0.0;
                    // serviceChrg = 0.0;
                    return -1;
            }
            double ticketCost = noOfTickets * (cost + (cost*gst/100) +(cost*serviceChrg/100));
            return ticketCost;
        }
    }

    public static void main(String[] args) {
        System.out.println("Enter the TicketInforamtion:");
        Scanner sc = new Scanner(System.in);
        String info = sc.nextLine();
        String [] ticketInfo = info.split(":");
        for(var e : ticketInfo)
        {
            System.out.println(e);
        } 

        String name = ticketInfo[0];
        int ticketNo = Integer.parseInt(ticketInfo[1]);
        String coach = ticketInfo[2];
        long mobNo = Long.parseLong(ticketInfo[3]);
        String  insurance = ticketInfo[4];
        TicketInfo t1 = new TicketInfo(name,ticketNo,coach,mobNo,insurance);
        double price = t1.calCosts(t1.coach,t1.noOfTicket);
        System.out.println("Price of the ticket is:"+price);
        System.out.println("Name of the customer:"+t1.name + " Coach number of the customer:"+t1.coach +" Phone number of the customer :"+t1.mobileNumber);
    }

 
}

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Date_Confrimation{
        public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.println("Enter the start date:");
        String  st = inp.nextLine();
        System.out.println("Enter the end date:");
        String  ed = inp.nextLine();

        DateTimeFormatter dateformatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate start = LocalDate.parse(st,dateformatter);

        LocalDate end = LocalDate.parse(ed,dateformatter);

        int cnt = 0;

        System.out.println("Enter the list of registration:");
        String registration = inp.nextLine();
        String list[] = registration.split(",");

        for(int i=0;i<list.length;i++){
             String dt = list[i];
             LocalDate date = LocalDate.parse(dt,dateformatter);
             
             if((date.isEqual(start) || date.isAfter(start)) && (date.isEqual(end) || date.isBefore(end))){
                cnt++;
             }
        }

        System.out.println("The res is: "+cnt);
    } 
}
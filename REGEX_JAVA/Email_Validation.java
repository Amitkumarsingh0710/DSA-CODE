import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Email_Validation{
    public static void main(String[] args) {

        //Using Pattern and Matcher class ----->

        //String name = "Amit Singh  12344567788";
        //Pattern p = Pattern.compile("\\w+\\s+\\w+");
        //Pattern p = Pattern.compile("\\d{5}");
        //Pattern p = Pattern.compile("\\d+");
        //Matcher m = p.matcher(name);


        // String email = "amit123@gmail.com";
        // //Pattern p = Pattern.compile("[.+@.+\\..+]");
        // Pattern p = Pattern.compile("^[A-Za-z0-9_.]+@[A-Za-z0-9]+\\.[A-Za-z0-9]{2,3}$");
        // Matcher m = p.matcher(email);

        // if(m.find()){
        //     System.out.printf("Your Email format is correct and your email is: %s\n",m.group());
        // }
        // else 
        // {
        //     System.out.println("Sorry incorrect Email format!");
        // }

        
        //Using String Matches method ---------->

        String name = "Amit_Singh";
        //String regex = "\\w+\\s+\\w+";
        String regex2 = "\\w+";
        boolean isValid= name.matches(regex2);
        System.out.println(isValid);
    }
}
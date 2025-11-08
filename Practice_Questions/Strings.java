import java.util.*;
public class Strings {
    //A-65
    //a-97
     public static void main(String args[])
     {
        //String fullName = "Amit Singh";

        // System.out.println("Full-Name is:"+fullName.trim());
        // System.out.println("Full-Name is:"+fullName);

        // System.out.println(fullName.substring(2,6));

        // for(int i=0;i<fullName.length();i++)
        // {
        //     int asciiVal = (int) fullName.charAt(i);
        //     System.out.println("The ascii value of "+fullName.charAt(i) +":"+ asciiVal);
        // }


        // System.out.println("Enter the number of elements:");
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // String arr[] = new String[n];
        // for(int i=0;i<n;i++)
        // {
        //     System.out.println("Enter the element:");
        //     Scanner scanner = new Scanner(System.in);
        //     String ele = scanner.next();
        //     arr[i]=ele;
        // }
        // int totalLength = 0;
        // for(int i=0;i<n;i++)
        // {
        //     System.out.print(arr[i] + "\t");
        //     totalLength += arr[i].length();
        // }
        // System.out.println("The combined length of all Strings in the array is: "+ totalLength);


        // String str = "Amit Hello eka Saval hai Tera liye";
        // String res="";
        // for(int i=0;i<str.length();i++)
        // {
        //     if(str.charAt(i)=='e')
        //     {
        //         res += 'i';
        //     }
        //     else{
        //         res += str.charAt(i);
        //     }
        // }
        // System.out.println("Modified string is: "+res);


        // String email = "amitsingh.0990@gmail.com";
        // String Username = "";
        // for(int i=0;i<email.length();i++)
        // {
        //    if(email.charAt(i)=='@')
        //    {
        //     break;
        //    }
        //    else{
        //      Username += email.charAt(i);
        //    }
        // }
        // System.out.println("The Username for your account is: "+Username);


        //Parse Int----------->
        // String num ="23444";
        // int number = Integer.parseInt(num);
        // System.out.println(number+45);

        //Parse String-------->
        // int n1 = 12345;
        // String str =  Integer.toString(n1);
        // System.out.println(str+"Hello");
        // System.out.println(n1+"Hello");


    //     //String BUILDER-------->
    //     StringBuilder str = new StringBuilder("Amit Hello eka Saval hai Tera liye");
    //      for(int i=0;i<str.length();i++)
    //     {
    //         if(str.charAt(i)=='e')
    //         {
    //              str.setCharAt(i,'i');
    //         }
           
    //     }

    //     // str.insert(11,'o');
    //     str.delete(5,9);

    //     // str.append("  Bass");
    //     // str.append("Tu thik hai toh");

    //     System.out.println("Modified string is: "+str);


    // String a = "hello";
    // String b = "HellO";
    // System.out.println("A :"+a.toLowerCase());
    // System.out.println("B :"+b.toLowerCase());

       // char ch = 'd'; postion 4 is for d 
       int r = 2; // position 2 is for b
       char ch1 = (char)(r+97-1);
       System.out.println("Character is: "+ch1);
    }
}

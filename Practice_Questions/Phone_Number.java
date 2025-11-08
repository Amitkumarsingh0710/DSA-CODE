import java.util.*;
public class  Phone_Number{

  public static int numVal(String num){
       switch(num){
          case "zero": return 0;
          case "one": return 1;
          case "two":return 2;
          case "three" : return 3;
          case "four" : return 4;
          case "five" : return 5;
          case "six" : return 6;
          case "seven" : return 7;
          case "eight" : return 8;
          case "nine" : return 9;
          default: return -1;

       }
  }
  public static void  main(String[] args){
     Scanner inp = new Scanner(System.in);
     System.out.println("Enter the String:");
      
     String phone = inp.nextLine();
     
     String phones[] = phone.split(" ");

     for(String ele : phones){
        System.out.println(ele + " ");
     }

     StringBuilder ans = new StringBuilder("");
     
     for(int i =0 ;i<phones.length;i++){
        int number = numVal(phones[i]);
        if( number!=-1){
            if(i>0 && phones[i-1].equals("double") ){
                ans.append(number);
                ans.append(number);
            }
            else if(i>0 && phones[i-1].equals("triple") ){
                ans.append(number);
                ans.append(number);
                ans.append(number);
            }
            else{
               ans.append(number);
            }
        }
     }
    System.out.println("The number is :" + ans);
  } 
}
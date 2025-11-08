import java.util.*;
public class Count_Vowels {

    public static void main(String[] args) {
         Scanner inp = new Scanner(System.in);
         System.out.println("Enter the String :");
         String str = inp.nextLine();
         
         char arr[] = str.toCharArray();
         int cnt = 1;
         StringBuilder ans = new StringBuilder();
         for(char ch : arr){
              System.out.println(ch +" ");
              if(ch =='A' || ch == 'E' || ch=='I' || ch=='O' ||ch=='U' || ch=='a' || ch=='e' || ch == 'i' || ch == 'o' || ch == 'u'){
                   if(cnt == 10) cnt = 1;
                   ans.append(cnt);
                   cnt++;
              }
              else{
                 ans.append(ch);
              }
         }

         String res = ans.reverse().toString();

         System.out.println("The result is: "+ res);
         
    }
}

import java.util.*;
class asciiVlaueSum{
   public static String sumAsciiVal(int b[],int tar){
      int len = b.length;
      boolean flag = false;
      Arrays.sort(b);
      for(int ele : b){
         System.err.println("ele is : "+ ele);
      }  

      StringBuilder ans =  new StringBuilder("");
      int i = 0 ;
      int j = len-1;

      while(i<j){
         if(b[i]+b[j] == tar){
            char ele1 = (char)b[i]; 
            System.out.println("Ele 1 is: "+ele1);
            ans.append(ele1);
            char ele2 = (char)b[j]; 
            System.out.println("Ele 1 is: "+ele2);
            ans.append(ele2); 
            flag = true;
            break;
            //return ans;
         }
         else if((b[i]+b[j]) > tar ){
              j--;
         }
         else{
            i++;
         }
      }
      return  flag == true ?ans.toString():"-1";
   }
   public static void main(String[] args) {
      Scanner  inp = new Scanner(System.in);
      System.out.println("Enter the length of the array:");
      int n = inp.nextInt();

      char arr[] = new char[n];
     
      
      for(int i=0;i<n;i++){
         System.out.println("Enter the characters:");
         char ele =  inp.next().charAt(0);
         arr[i] = ele;
      }

      int asciiArr[] = new int[n];

      for(int i =0 ;i<n;i++){
          int asciiVal = (int)arr[i];
          asciiArr[i] = asciiVal;
          //System.err.println(asciiVal); 
      }

      for(int ele : asciiArr){
         System.err.println("ele is : "+ ele);
      }

      String res = "";
      res += sumAsciiVal(asciiArr,199);

      System.out.println("The result is :" + res);
   }
}
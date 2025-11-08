public class Wrapped_Items {
    public static void main(String[] args) {
         String str = "5aart6i7io8o5o56";
         char[] arr = str.toCharArray();
         int cnt = 0;
         for(int i =1;i<arr.length;i++){
              if(!Character.isDigit(arr[i])){
                  char left = arr[i-1];
                  char right = arr[i+1];
                  if(Character.isDigit(left) && Character.isDigit(right)){
                       cnt++;
                       System.out.println("Packed ele is:  "+arr[i]);
                  }
              }
         }
         System.out.println("The count of packed element is: "+cnt);
    }
}

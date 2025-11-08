import java.util.*;
public  class Alter_String_Pos{

    public static int calculatePos(char ch){ 
            int ascii = (int)(ch - 'a') ;
            int pos = ascii + 1;
            //System.out.println("POS of character "+ch + " is : "+pos);
        return pos;
    }

    public static void main(String[] args) {
        HashMap<Integer,Character> mp = new HashMap<>();
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter the String:");
        String str = inp.next();
        char arr[] = str.toCharArray();
        int i =0;

        while(i<arr.length){
            char ch = arr[i];
            int pos = calculatePos(ch);
            if(!mp.containsKey(pos)){
                mp.put(pos,ch);
            }
            i++;
        }

          for(int j=0 ;j<arr.length;j++){
            int pos = calculatePos(arr[j]);
            int root = (int) Math.sqrt(pos);
            if(root*root == pos){ // checking perfect square or not
                //checking  left or right character position-------->
                 if((j>0 && calculatePos(arr[j-1]) == root) || (j<(arr.length-1) && calculatePos(arr[j+1]) == root)){
                    continue;
                 }
                 else{
                    arr[j] = mp.get(root);
                 }
            }
        }

        for(char ch : arr){
            System.out.print(ch+ " ");
        }
    }
}
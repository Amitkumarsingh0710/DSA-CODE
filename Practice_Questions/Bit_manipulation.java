import java.util.*;
public class Bit_manipulation{
    public static int getBit(int num,int pos){
        int bitMask = 1<<pos;
        int ans = num & bitMask;
        if(ans!=0)
        {
            return 1;
        }
        else return 0;
    }

    public static int clearBit(int num , int pos )
    {
          int bitMask = 1<<pos;
          int maskCom = ~(bitMask);
          int ans = num & maskCom;
          return ans;
    }

    public static int bitUpdate(int num,int pos )
    {
        int bitMask = 1<<pos;
        System.out.println(bitMask);
        if(getBit(num, pos) == 1)
        {
             int maskCom = ~(bitMask);
            // System.out.println(maskCom);
            int ans = num & maskCom;
            // System.out.println(ans);
            return ans;
        }
        else{
            int ans = num | bitMask;
            return ans;
        }
    }
    {

    }
    public static void main(String[] args) {
        // int a = 102;
        // int b = 105;
        // System.out.println("Bit wise And: "+ (a&b));
        // System.out.println("Bit wise XOR: "+ (a^b));
        // System.out.println("Bit wise OR: "+ (a|b));
        // System.out.println("Bit wise Complement: "+  ~(~a));
        // System.out.println("Bit wise left shift: "+ (a<<2));
        // System.out.println("Bit wise Right shift: "+ (a>>2));

        // System.out.println("Bit wise Right shift: "+ (5<<4));

        System.out.println("Enter the number:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("Enter the bit you want to get:");
        int pos = sc.nextInt();

        // int ans = getBit(num, pos-1);
        // System.out.println("The bit at position"+ pos +" is : "+ans); 

        // int ans = bitUpdate(num, pos-1);
        // System.out.println("The new number after updating the bit at "+ pos +" is : "+ans); 

        int ans = clearBit(num, pos-1);
        System.out.println("The new number after the bit is cleared at the "+ pos +" is : "+ans); 
    }
}
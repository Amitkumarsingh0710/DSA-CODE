public class Pattern2 {
    public static void main(String[] args) {
        for(int i=0;i<5;i++)
        {
            for(int j=0;j<(5-i);j++){
                if(j%2==0) System.out.print("X");
                else System.out.print("#");
            }
            System.out.print("\n");
        }
    }
}

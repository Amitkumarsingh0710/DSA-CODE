import java.util.*;
public class SET_INTERFACE {
    public static void HasH_SET()
    {
        HashSet<Integer> hs = new HashSet<Integer>();
        hs.add(2);
        hs.add(2);
        hs.add(67);
        hs.add(56);
        // System.out.println(hs);
        // System.out.println(hs.contains(67));

        //CONCEPT OF ITERATOR----------->
        Iterator it = hs.iterator();

        while(it.hasNext())
        {
            System.out.print(it.next() +" ");
        }
    }
    public static void main(String args[])
    {
         HasH_SET();
    }
}

import java.util.*;

public class MAP_INTERFACE {
    public static void HASH_MAP()
    {
       Map<Integer,String> mp = new HashMap<Integer,String>();
       mp.put(1,"China");
       mp.put(2,"USA");
       mp.put(3,"India");
       mp.put(4,"Japan");
       mp.put(5,"Russia");
    //    System.out.println(mp);
    //    System.out.println(mp.containsKey(2));
    //    System.out.println(mp.containsValue("Banna"));

       mp.replace(1,"USA");
       mp.replace(2, "China");

       

      //  System.out.println(mp.get(3));
      //  System.out.println(mp.get(67));
    //    System.out.println(mp.entrySet());
    //    System.out.println(mp.keySet());
    //    System.out.println(mp.values());

    //    for(var i : mp.values()){
    //       System.out.println(i +" ");
    //    }

      //  for(var e : mp.entrySet())
      //  {
      //    System.out.print(e.getKey() + " :");
      //    System.out.println(e.getValue());
      //  }

      // for(Map.Entry<Integer,String> e:mp.entrySet())
      // {
      //    System.out.println(e);
      // }

      Set<Integer> keys = mp.keySet();
      for(var key : keys)
      {
        System.out.println(mp.get(key));
      }

    }
    public static void main(String args[])
    {
       HASH_MAP();
    }
}

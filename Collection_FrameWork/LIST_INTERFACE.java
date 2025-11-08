import java.util.*;
public class LIST_INTERFACE {

     public static void ArrayLIST()
     {
         // Integer , Boolean , String , Float
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(23);
        list.add(34);
        list.add(56);

        System.out.println(list);

        int ele = list.get(2);
        System.out.println("Element at index 2 is:"+ ele );

        list.add(1,39);
        System.out.println(list);

        list.set(2,90);
        list.add(78);
        list.remove(3);

        for(int i=0;i<list.size();i++)
        {
            System.out.println(list.get(i));
        }

        // SORTING------>
        Collections.sort(list);
        System.out.println(list);
     }
    
     public static void STACK()
     {
         Stack<String> str = new Stack<String>();
         str.push("Amit");
         str.push("Kumar");
         str.push("Singh");

         System.out.println(str);
         System.out.println("Peak ele is: "+str.peek());
         String ele = str.pop(); // remove and get ele both
         System.out.println("Pop out el is :"+ele);
         System.out.println(str);
         System.out.println(str.empty()); // check empty or not (return boolean)
     }

     public static void Linked_List(){
         LinkedList<Integer> ll = new LinkedList<>();
         LinkedList<Integer> ll1 = new LinkedList<>();
         LinkedList<Integer> ll2 = new LinkedList<>();

         ll1.offer(23);
         ll1.addFirst(45);

         ll2.addFirst(67);
         ll2.addLast(89);
         ll2.addLast(100);

         ll.addAll(ll1);
         ll.addAll(ll2);
         System.out.println(ll);
        //  System.out.println(ll);

        // //reverse order-------->
        // Iterator it = ll.descendingIterator();
        // while(it.hasNext())
        // {
        //     System.out.println(it.next());
        // }

        //Iteration from an given index------->
        Iterator it1 = ll.listIterator(2);
        while(it1.hasNext())
        {
            System.out.println(it1.next());
        }
     }
     
    public static void main(String args[]){
        // ArrayLIST();
        // STACK();
        Linked_List();
    }
    
    
}

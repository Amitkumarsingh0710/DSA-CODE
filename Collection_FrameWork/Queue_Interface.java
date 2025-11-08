import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class Queue_Interface {
    public static void Linked_List()
    {
           LinkedList<Integer> que = new LinkedList<>();
           que.offer(10);
           que.offer(20);
           que.offer(30);
           System.out.println(que);

           System.out.println(que.peek());
           int ele = que.poll();
           System.out.println(ele);
    }
    
    public static void Priority_Queue()
    {
        //PriorityQueue<Integer> pq = new PriorityQueue<>();  // min priority queue
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder()); // max priority queue
        pq.add(10);
        pq.add(7);
        pq.add(3);
        pq.add(6);
        System.out.println(pq);
        System.out.println(pq.peek());
        System.out.println(pq.poll());
        System.out.println(pq);
        System.out.println(pq.peek());
        System.out.println(pq.poll());
        System.out.println(pq);
    } 

    public static void Array_Deque()
    {
       ArrayDeque<Integer> dq= new ArrayDeque<>();
       dq.add(23);
       dq.addFirst(90);
       dq.addFirst(34);
       dq.addLast(67);
       dq.addLast(78);
       System.out.println(dq);
       System.out.println(dq.peekFirst());
       System.out.println(dq.pollFirst());
       System.out.println(dq.pollLast());
       System.out.println(dq);
    }
    public static void main(String args[]){
            // Linked_List();
            //Priority_Queue();
            Array_Deque();
    }
}


import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
class PriorityQueueji{
    public static void main(String[]args){
    Queue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder());            // BY THE PRIORITY QUEUE WE GET THE MIN HEAP AUTOMATICALLY  // WITH THE COMPARATOR WE GET THE MAX HEAP
    pq.offer(23);
    pq.offer(10);
    pq.offer(29);
    pq.offer(49);
    pq.offer(03);
    System.out.println(" the Queue is here : "+ pq);
  
    }
}
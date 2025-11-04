// it is the double ended queue we can add and remove the element from the both sie and peek as well 

import java.util.ArrayDeque;


class DeQueueji{
public static void main(String[]args){
   ArrayDeque<Integer> adq=new ArrayDeque<>();
   adq.offer(24);     // simple add as the Queue
   adq.offerFirst(254);     // add in the head
   adq.offerLast(975);       //add in  the last 
   adq.offer(3648);
   adq.offer(247);
   System.out.println(adq);      // IS KE ANDER PEEK FIRST PEEK LAST PEEK POLL FIRST POLL LAST POLL YE SB BHI AATE HAI RADHE RADHE 
}
}
import java.util.Queue;
import java.util.LinkedList;

class Queueji{
    public static void main(String[]args){
        Queue<Integer> ji= new LinkedList<>();
        ji.offer(24);
        ji.offer(2225);
        ji.offer(335849);
        System.out.println("the no. is here " + ji);
        // System.out.println(" the deleted no. is here : "+ ji.poll());
        System.out.println(" the deleted no. is here : "+ ji.remove(24));
      System.out.println("the the peek element is : "+ji.peek())  ;
      System.out.println("the no. is here " + ji);
    

    }
}
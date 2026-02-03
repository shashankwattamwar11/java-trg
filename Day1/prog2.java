import java.util.*;
 class prog2 {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);

        System.out.println("Queue: " + q);
        System.out.println("Dequeue: " + q.remove());
        System.out.println("Queue after dequeue: " + q);
        
    }
    
}
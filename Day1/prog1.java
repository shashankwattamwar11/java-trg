//priority queue

import java.util.PriorityQueue;

class prog1 {
    public static void main(String[] args) {
        {
            PriorityQueue<Integer> pq = new PriorityQueue<>();
            pq.offer(10);
            pq.offer(20);
            pq.offer(15);

            System.out.println("Data in pq is " + pq);
            System.out.println("deleting data from pq");

            while (!pq.isEmpty()) {
                System.out.println("Removed element: " + pq.poll());
            }
        }
    }

    
}

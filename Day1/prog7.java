import java.util.PriorityQueue;

class prog7 {
    public static void main(String[] args) {
        int nos[] = {34, 23, 45, 67, 89, 23, 45, 67};
        int k = 3; // choose k (e.g., 3rd largest)
        System.out.println("nos[] contain");
        for (int i = 0; i < nos.length; i++)
            System.out.print(nos[i] + " ");

        System.out.println("\n" + k + "th largest element from given array is " + getKLargest(nos, k));
    }

    static int getKLargest(int nos[], int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int no : nos) {
            pq.offer(no);
            if (pq.size() > k)
                pq.poll();
        }
        return pq.peek();
    }
}


import java.util.LinkedList;
import java.util.Scanner;

public class prog11 {

    static LinkedList<Integer> rotateLL(LinkedList<Integer> L, int k) {
        for (int i = 0; i < k; i++) {
            L.add(0, L.get(L.size() - 1));
            L.remove(L.size() - 1);
        }
        return L;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no. of nodes for linked list: ");
        int no_nodes = sc.nextInt();

        LinkedList<Integer> L = new LinkedList<>();

        System.out.println("Enter the data for each node: ");
        for (int i = 0; i < no_nodes; i++) {
            System.out.print("Enter data for node " + (i + 1) + ": ");
            L.add(sc.nextInt());
        }

        System.out.print("Enter the value of k:- ");
        int k = sc.nextInt();

        k = k % L.size();

        System.out.println("Original Linked List: " + L);

        if (k != 0) {
            L = rotateLL(L, k);
            System.out.println("After rotation, LL contains: " + L);
        }
    }
}
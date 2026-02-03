import java.util.HashSet;
class Node {
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}
public class prog5 {
    Node head;

    void append(int new_data) {
        Node new_node = new Node(new_data);
        if (head == null) {
            head = new_node;
            return;
        }
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = new_node;
    }

    void removeDuplicates() {
        HashSet<Integer> seen = new HashSet<>();
        Node current = head;
        Node prev = null;
        while (current != null) {
            if (seen.contains(current.data)) {
                prev.next = current.next; // Remove duplicate
            } else {
                seen.add(current.data);
                prev = current;
            }
            current = current.next;
        }
    }

    void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        prog5 list = new prog5();
        list.append(10);
        list.append(20);
        list.append(10);
        list.append(30);
        list.append(20);
        list.append(40);

        System.out.println("Linked List before removing duplicates:");
        list.printList();

        list.removeDuplicates();

        System.out.println("Linked List after removing duplicates:");
        list.printList();
    }
}
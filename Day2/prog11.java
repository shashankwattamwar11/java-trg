
import java.util.LinkedList;

public class prog11 {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        System.out.println("LL1 contains " + list);
        LinkedList<Integer> l2;
        l2 = reorderLL1(list);
        System.out.println("LL2 contain " + l2);
    }
    static LinkedList<Integer> reorderLL1(LinkedList<Integer> l1) {
        LinkedList<Integer> l2 = new LinkedList<>();
        for (int i = 0;i<l1.size();i++) 
            {
            if (i % 2 == 0) 
                l2.add(l1.get(i));
            }
        for (int i = 0;i<l1.size();i++) 
            {
            if (i % 2 != 0) 
                l2.add(l1.get(i));
            }
        return l2;
    }
    
}

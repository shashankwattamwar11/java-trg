//write a menthod to determine whether 2 link list intersect or not if they intersect display the value 
 class node {
    int data;
    node next;

    node(int no)
    {
        data=no;
        next=null;
    }
}
class prog12
{
    public static void main(String[] args) {
        node head1=new node(10);
        head1.next=new node(20);
        head1.next.next=new node(30);
        head1.next.next.next=new node(40);
        head1.next.next.next.next=new node(50);

        node head2=new node(5);
        head2.next=new node(15);
        head2.next.next=head1.next.next; //intersection at node with value 30

        node intersect = chekintersection(head1, head2);
        if(intersect != null)
        {
            System.out.println("given 2 LLs do not intersect");
        }
        else
        {
            System.out.println("given 2 LLs intersect at node with value: " + intersect.data);
        }
    }

    public static node chekintersection(node head1, node head2)
    {
        node p1 = head1, p2 = head2;
        while(p1 != p2)
        {
            if(p1 == null)
                p1 = head2;
            else
                p1 = p1.next;
            
            if(p2 == null)
                p2 = head1;
            else
                p2 = p2.next;
        }
        return p1;
    }
}
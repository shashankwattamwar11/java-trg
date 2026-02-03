// Given a LinkedList of integer values. Accept an int value from user & rotate the LL from right using that value
// For eg  l = [10,20,30,40,50], r = 2 then l = [40,50,10,20,30]
// For eg  l = [10,20,30,40,50], r = 5 then l = [10,20,30,40,50]
// Hint - Think of some arithmetical operations on "r" to remove the unwanted rotations
// HW Assignment
// To get the minimum no of rotations, we will use the modulus operator
// 1%5 (rotations=1,size of LL=5) = 1
// 2%5 = 2, 3%5 = 3, 4%5 = 4, 5%5 = 0, 6%5 = 1, 7%5 = 2, 8%5 = 3, ......, 20%5 = 0
// Here we are going for self initialised LL but accept the rotations from user
import java.util.LinkedList;
import java.util.Scanner;

class  prog4
{
	public static void main(String args[ ])
	{
		LinkedList<Integer> ll = new LinkedList<>();
		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.add(40);
		ll.add(50);
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the no of rotations : ");
		int r = sc.nextInt();
		System.out.println("Given LL of integers is " + ll);
		r = r % ll.size();
		if (r != 0)
			ll = rotateLL(ll,r);

		System.out.print("After rotating the LL, it contains " + ll);
	}

	static LinkedList<Integer> rotateLL(LinkedList<Integer> ll,int r)
	{
		System.out.println("Inside rotateLL()");
		for (int i=0;i<r;i++)
		{
			// get a copy of last element as first element
			ll.add(0,ll.get(ll.size()-1));
			ll.removeLast();  // get rid of last element
		}
		return ll;
	}
}
import java.util.Scanner;

public class prog3 {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a integer: ");
        int no = sc.nextInt();
        int revno = getRevno(no);
        System.out.println("Reverse of the number is:" +revno);
    }
    static int getRevno(int no)
    {
        if(no == Integer.MIN_VALUE)
            return 0;
        boolean positive = true;
        if(no < 0)
        {
            positive = false;
            no = -no;
        }
        long revno = 0;
        while (no != 0) {
            revno = revno * 10 + no%10;
            no /= 10;
            if(revno < Integer.MIN_VALUE || revno > Integer.MAX_VALUE)
                return 0;
        }
        if(!positive)
            return (int) -revno;
        return(int) revno;
    }
}
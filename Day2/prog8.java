public class prog8 {
    public static void main(String args[])
    {
        int nos[] = {1,2,3,4,5,}, w= 3;
        System.out.println("nos[] contains");
        for(int i=0;i<nos.length;i++)
            System.out.print(nos[i]+" ");
        System.out.print("\nMax sum of element from subarray of nos[] for window size" + w + "is" + getMaxSum(nos,w));
    }
    static int getMaxSum(int nos[], int w)
    {
        int curr_sum=0, max_sum=0;
        for(int i=0;i<w;i++)
            curr_sum += nos[i];
        max_sum = curr_sum;
        for(int i=w;i<nos.length;i++)

        {
            curr_sum = curr_sum - nos[i-w] + nos[i];
            if(curr_sum > max_sum)
                max_sum = curr_sum;
        }
        return max_sum;
    }
}

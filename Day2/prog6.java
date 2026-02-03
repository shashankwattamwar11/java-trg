public class prog6 {
    public static void main(String[] args) {
        int nos[] = {9, 9, 9};
        System.out.print("given array of nos is");
        for(int i=0;i<nos.length;i++)
            System.out.print(nos[i]+" ");
        System.out.print("\nTarget sum is " + target);
        System.out.print("is sum of any 2 distinct elements equal to target ? " + isSumTarget(nos, target));
        }
        static boolean isSumTarget(int nos[], int target)
        { 
            for(int i=0;i<nos.length-1;i++)
            {
                for(int j=i+1;j<nos.length;j++)
                {
                    if(nos[i] + nos[j] == target)
                    {
                        System.out.println("pair found," + nos[i] +
                        ");
                    }
                }
            }
        }
    }
}

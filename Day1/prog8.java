import java.util.HashMap;
class prog8 {
    public static void main(String[] args) {
        int nos[] = {12,3,4,5,6,10}, target=9;
        System.out.println("give array nos is");
        for(int i=0;i<nos.length;i++)
            System.out.print(nos[i]+" ");
        System.out.println("\ntarget = "+target);
        System.out.println("is sum of any 2 distinct elements equal to target? "+ issumTarget(nos,target));
    }
    static boolean issumTarget(int nos[], int target)
    {
        HashMap<Integer, Boolean> map = new HashMap<>();
        for(int i=0;i<nos.length;i++)
        {
            int complement = target - nos[i];
            if(map.containsKey(complement))
                return true;
            map.put(nos[i], true);
        }
        return false;
    }
    
}

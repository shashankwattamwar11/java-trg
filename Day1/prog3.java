public class prog3 {
    public static void main(String[] args) {
        int nos[] = {34, 23, 45, 67, 89};
        int i;
        System.out.println("give array is ");
        for(i=0; i<nos.length; i++)
            System.out.println(nos[i] + " ");
        nos = removeDuplicate(nos);
        System.out.println("array after removing duplicates");
        for(i=0; i<nos.length; i++)
            System.out.println(nos[i] + " ");
    }
    static int[] removeDuplicate(int nos[])
    {
        int n = nos.length;
        if (n == 0 || n == 1) {
            return nos;
        }
        int[] temp = new int[n];
        int j = 0;
        for (int i = 0; i < n - 1; i++) {
            if (nos[i] != nos[i + 1]) {
                temp[j++] = nos[i];
            }
        }
        temp[j++] = nos[n - 1];
        int[] result = new int[j];
        for (int i = 0; i < j; i++) {
            result[i] = temp[i];
        }
        return result;



    }
    
}

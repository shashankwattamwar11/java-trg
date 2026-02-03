class Prog4 {
    public static void main(String args[]) {

        int[] nos = {1, 2, 3};

        System.out.println("Initially array is:");
        for (int i = 0; i < nos.length; i++) {
            System.out.print(nos[i] + " ");
        }

        nos = addToArray(nos);

        System.out.println("\nAfter adding 1 to last digit array is:");
        for (int i = 0; i < nos.length; i++) {
            System.out.print(nos[i] + " ");
        }
    }

    static int[] addToArray(int[] nos) {
        int len = nos.length;

        for (int i = len - 1; i >= 0; i--) {
            if (nos[i] != 9) {
                nos[i]++;
                return nos;
            }
            nos[i] = 0;
        }

        // If all digits were 9
        int[] result = new int[len + 1];
        result[0] = 1;
        return result;
    }
}
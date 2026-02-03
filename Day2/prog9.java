public class prog9 {
    public static void main(String[] args) {
        String s = "abc";
        printSS(s,0,"");
    }
    static void printSS(String s, int index, String ss) {
        if(index == s.length()) {
            System.out.println(ss + " ");
            return;
        }
        printSS(s, index + 1, ss + s.charAt(index));
        printSS(s, index + 1, ss);
    }
}

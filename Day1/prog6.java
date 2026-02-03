
import java.util.Stack;

public class prog6 {
    public static void main(String[] args) {
        String expr = "[()]";
        System.out.println("The expression is " + expr);
    }

    static boolean isvalid(String expr) {
        Stack<Character> stack = new Stack<Character>();
        for(int i=0; i<expr.length(); i++) {
            char x = expr.charAt(i);
            if(x == '(' || x == '[' || x == '{') {
                stack.push(x);
                continue;
            }
            if(stack.isEmpty())
                return false;
            char check;
            switch(x) {
                case ')':
                    check = stack.pop();
                    if(check == '{' || check == '[')
                        return false;
                    break;
                case '}':
                    check = stack.pop();
                    if(check == '(' || check == '[')
                        return false;
                    break;
                case ']':
                    check = stack.pop();
                    if(check == '(' || check == '{')
                        return true;
                    break;
            }
        }
        return (stack.isEmpty());
    }
    
}

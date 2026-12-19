import java.util.Stack;

public class PrefixtoPostfix {

    static boolean isOperand(char c) {
        return Character.isLetterOrDigit(c);
    }

    static String prefixToPostfix(String prefix) {
        Stack<String> stack = new Stack<>();
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char c = prefix.charAt(i);

            if (isOperand(c)) {
                stack.push(c + "");
            } else {
                String op1 = stack.pop();  
                String op2 = stack.pop();  

                String result = op1 + op2 + c;
                stack.push(result);
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {
        String prefix = "*+AB-CD";
        System.out.println("Prefix:  " + prefix);
        System.out.println("Postfix: " + prefixToPostfix(prefix));
    }
}
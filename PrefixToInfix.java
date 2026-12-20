import java.util.Stack;

public class PrefixToInfix {

    static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    static String prefixToInfix(String prefix) {
        Stack<String> stack = new Stack<>();

        // Right to left scan
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char c = prefix.charAt(i);

            if (c == ' ') continue;

            if (isOperator(c)) {
                String op1 = stack.pop(); 
                String op2 = stack.pop(); 

                String expr = "(" + op1 + c + op2 + ")";
                stack.push(expr);
            } else {
                stack.push(c + "");
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {
        String prefix = "+A*BC";
        System.out.println("Prefix : " + prefix);
        System.out.println("Infix  : " + prefixToInfix(prefix));

        System.out.println();

        String prefix2 = "*-A/BC-/AKL";
        System.out.println("Prefix : " + prefix2);
        System.out.println("Infix  : " + prefixToInfix(prefix2));
    }
}
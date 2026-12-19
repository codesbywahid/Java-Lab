import java.util.Stack;

public class PrefixtoPostfix {

    // Check karo operand hai ya nahi (letter ya digit)
    static boolean isOperand(char c) {
        return Character.isLetterOrDigit(c);
    }

    static String prefixToPostfix(String prefix) {
        Stack<String> stack = new Stack<>();

        // Right se left padho
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char c = prefix.charAt(i);

            if (isOperand(c)) {
                // Operand — stack mein push karo
                stack.push(c + "");
            } else {
                // Operator — do elements pop karo
                String op1 = stack.pop();  // pehla operand
                String op2 = stack.pop();  // doosra operand

                // Postfix banao: op1 + op2 + operator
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
        // Output: AB+CD-*
    }
}
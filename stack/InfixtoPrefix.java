package stack;

import java.util.Scanner;
import java.util.Stack;

public class InfixtoPrefix {
    public static int priority(char x) {
        if (x == '^') {
            return 3;
        }
        if (x == '*' || x == '/') {
            return 2;
        }
        if (x == '+' || x == '-') {
            return 1;
        }
        return 0;
    }

    public static String infixToPrefix(String str) {
        // Step 1: Reverse the infix expression
        StringBuilder reversedStr = new StringBuilder(str).reverse();
            System.out.println(reversedStr);
        // Step 2: Swap '(' with ')' and vice versa
        for (int i = 0; i < reversedStr.length(); i++) {
            if (reversedStr.charAt(i) == '(') {
                reversedStr.setCharAt(i, ')');
            } else if (reversedStr.charAt(i) == ')') {
                reversedStr.setCharAt(i, '(');
            }
        }
        System.out.println(reversedStr);

        // Step 3: Convert to Postfix
        Stack<Character> st = new Stack<>();
        StringBuilder newSt = new StringBuilder("");

        for (int i = 0; i < reversedStr.length(); i++) {
            char ch = reversedStr.charAt(i);
            
            if (Character.isLetterOrDigit(ch)) { // Operand
                newSt.append(ch);
            } else if (ch == '(') {
                st.push(ch);
            } else if (ch == ')') {
                while (!st.isEmpty() && st.peek() != '(') {
                    newSt.append(st.pop());
                }
                st.pop(); // Remove '('
            } else { // Operator
                while (!st.isEmpty() && priority(st.peek()) > priority(ch)) {
                    newSt.append(st.pop());
                }
                st.push(ch);
            }
        }

        while (!st.isEmpty()) {
            newSt.append(st.pop());
        }

        // Step 4: Reverse postfix result to get prefix
        return newSt.reverse().toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Infix Expression: ");
        String str = sc.next();
        sc.close();

        String prefix = infixToPrefix(str);
        System.out.println("Prefix Expression: " + prefix);
    }
}

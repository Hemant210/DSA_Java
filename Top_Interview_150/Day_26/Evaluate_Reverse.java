package Top_Interview_150.Day_26;

import java.util.Stack;

public class Evaluate_Reverse {
    public static int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for(String token : tokens){
            if (isoperator(token)) {
                int a = stack.pop();
                int b = stack.pop();
                stack.push(applyoperator(a, b, token));
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }

    private static Integer applyoperator(int a, int b, String operator) {
        switch (operator) {
            case "+" : return a + b;
            case "-" : return a - b;
            case "*" : return a * b;
            case "/" : return a / b;
            default: throw new IllegalArgumentException("Invalid Operator"); 
        }
    }

    private static boolean isoperator(String token) {
        return "+-*/".contains(token);
    }

    public static void main(String[] args) {
        String[] tokens = { "2", "1", "+", "3", "*" };

        System.out.println(evalRPN(tokens));
    }
}

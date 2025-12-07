package ir.ac.kntu.stack;

import java.util.HashMap;
import java.util.Stack;

public class StackMethods {

    public static void main(String[] args) {
        StackMethods stackMethods = new StackMethods();
        String infix = "a+b*(c^d-e)+(f+g*h)-i";
        String postfix = "abcd^e-*+fgh*++i-";
        String prefix = "-++a*b-^cde+f*ghi";
//        System.out.println(stackMethods.infixToPostfix(infix));
//        System.out.println(stackMethods.infixToPrefix(infix));
//        System.out.println(stackMethods.postfixToInfix(postfix));
//        System.out.println(stackMethods.prefixToInfix(prefix));
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('a', 1);
        map.put('b', 2);
        map.put('c', 3);
        map.put('d', 4);
        map.put('e', 5);
        map.put('f', 6);
        map.put('g', 7);
        map.put('h', 8);
        map.put('i', 9);
        System.out.println(stackMethods.evaluateInfix(infix, map));
        System.out.println(stackMethods.evaluatePostfix(postfix, map));
        System.out.println(stackMethods.evaluatePrefix(prefix, map));
    }

    private int precedence(char c) {
        if (c == '^')
            return 3;
        else if (c == '/' || c == '*')
            return 2;
        else if (c == '+' || c == '-')
            return 1;
        else
            return -1;
    }

    private int operation(int a, int b, char op) {
        switch (op) {
            case '+' -> {
                return a + b;
            }
            case '-' -> {
                return a - b;
            }
            case '*' -> {
                return a * b;
            }
            case '/' -> {
                return a / b;
            }
            case '^' -> {
                return (int) Math.pow(a, b);
            }
            default -> {
                return -1;
            }
        }
    }


    // operator stack should always be filled precedence 'strictly' ascending
    // one operator stack and a result string is needed
    // pushing process is easy by appending one char at a time
    private String infixToPostfix(String infix) {
        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();
        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) {
                postfix.append(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (stack.peek() != '(') {
                    postfix.append(stack.pop());
                }
                stack.pop();
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^') {
                if (stack.empty()) {
                    stack.push(c);
                } else {
                    while (!stack.empty() && precedence(c) <= precedence(stack.peek()) && stack.peek() != '(') {
                        postfix.append(stack.pop());
                    }
                    stack.push(c);
                }
            } else {
                System.out.println("wrong input");
                break;
            }
        }
        while (!stack.empty()) {
            postfix.append(stack.pop());
        }
        return postfix.toString();
    }

    // operator stack should always be filled precedence 'strictly' ascending
    // one operand stack<string> and an operator stack is needed
    // pushing process is operator + operand 2 + operand 1
    private String infixToPrefix(String infix) {
        Stack<String> operand = new Stack<>();
        Stack<Character> operator = new Stack<>();
        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) {
                operand.push(c + "");
            } else if (c == '(') {
                operator.push(c);
            } else if (c == ')') {
                while (operator.peek() != '(') {
                    String temp = operand.pop();
                    operand.push(operator.pop() + operand.pop() + temp);  //operator + operand 2 + operand 1
                }
                operator.pop();
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^') {
                if (operator.empty()) {
                    operator.push(c);
                } else {
                    while (!operator.empty() && precedence(c) <= precedence(operator.peek()) && operator.peek() != '(') {
                        String temp = operand.pop();
                        operand.push(operator.pop() + operand.pop() + temp);  //operator + operand 2 + operand 1
                    }
                    operator.push(c);
                }
            } else {
                System.out.println("wrong input");
                break;
            }
        }
        while (!operator.empty()) {
            String temp = operand.pop();
            operand.push(operator.pop() + operand.pop() + temp);  //operator + operand 2 + operand 1
        }
        return operand.pop();
    }

    // one operand stack<string> is needed
    // pushing process is operand 2 + operator + operand 1
    private String postfixToInfix(String infix) {
        Stack<String> operand = new Stack<>();
        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) {
                operand.push(c + "");
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^') {
                String temp = operand.pop();
                operand.push('(' + operand.pop() + c + temp + ')');   //operand 2 + operator + operand 1
            } else {
                System.out.println("wrong input");
                break;
            }
        }
        return operand.pop();
    }

    // one operand stack<string> is needed
    // pushing process is operand 1 + operator + operand 2
    // postfixToInfix but right to left iteration
    private String prefixToInfix(String prefix) {
        Stack<String> operand = new Stack<>();
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char c = prefix.charAt(i);
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) {
                operand.push(c + "");
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^') {
                operand.push('(' + operand.pop() + c + operand.pop() + ')');   //operand 1 + operator + operand 2
            } else {
                System.out.println("wrong input");
                break;
            }
        }
        return operand.pop();
    }

    private int evaluateInfix(String string, HashMap<Character, Integer> map) {
        Stack<Integer> operand = new Stack<>();
        Stack<Character> operator = new Stack<>();
        for (int i = 0; i < string.length(); i++) {
            char c = string.charAt(i);
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                operand.push(map.get(c));
            } else if (c == '(') {
                operator.push(c);
            } else if (c == ')') {
                while (operator.peek() != '(') {
                    int b = operand.pop();
                    int a = operand.pop();
                    operand.push(operation(a, b, operator.pop()));
                }
                operator.pop();
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^') {
                if (operator.empty()) {
                    operator.push(c);
                } else {
                    while (!operator.empty() && precedence(c) <= precedence(operator.peek()) && operator.peek() != '(') {
                        int b = operand.pop();
                        int a = operand.pop();
                        operand.push(operation(a, b, operator.pop()));
                    }
                    operator.push(c);
                }
            } else {
                System.out.println("wrong input");
                break;
            }
        }
        while (!operator.empty()) {
            int b = operand.pop();
            int a = operand.pop();
            operand.push(operation(a, b, operator.pop()));
        }
        return operand.pop();
    }

    private int evaluatePostfix(String postfix, HashMap<Character, Integer> map) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);

            if (Character.isLetter(c)) {
                stack.push(map.get(c));
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^') {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(operation(a, b, c));
            } else {
                System.out.println("Invalid character in postfix expression.");
                break;
            }
        }
        return stack.pop();
    }

    private int evaluatePrefix(String prefix, HashMap<Character, Integer> map) {
        Stack<Integer> stack = new Stack<>();
        for (int i = prefix.length() - 1; i >= 0; i--) {
            char c = prefix.charAt(i);

            if (Character.isLetter(c)) {
                stack.push(map.get(c));
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^') {
                int a = stack.pop();
                int b = stack.pop();
                stack.push(operation(a, b, c));
            } else {
                System.out.println("Invalid character in prefix expression.");
                break;
            }
        }
        return stack.pop();
    }
}

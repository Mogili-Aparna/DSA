package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;

/*
* Assumptions:
*   no unary operators
*   whitespaces as operands
*   valid parenthesis*/
public class InfixToPostFix {
    HashMap<Character, Integer> precedence;
    HashMap<Character, Integer> associativity;
    InfixToPostFix(){
        precedence = new HashMap<>();
        /*
         * -1 special case/highest
         *  2 highest
         *  1 high
         *  0 lowest
         * */
        precedence.put('(',-1);
        precedence.put(')',-1);
        precedence.put('^',2);
        precedence.put('*',1);
        precedence.put('/',1);
        precedence.put('%',1);
        precedence.put('+',0);
        precedence.put('-',0);
        /*
        *  0 right to left
        *  1 left  to right
        * */
        associativity = new HashMap<>();
        associativity.put('^',0);//right to left - push
        associativity.put('*',1);//left to right - pop
        associativity.put('/',1);
        associativity.put('%',1);
        associativity.put('+',1);
        associativity.put('-',1);

    }
    /*
    Time complexityO(n)
    Auxiliary spaceO(n)
    Each operator is pushed once and popped at most once. The nested while loop does not make this O(n²).*/
    public String infixToPostFix(String infix) {
        if(infix ==null || infix.isEmpty())return "";
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            if (precedence.containsKey(c)) {
                if(c == '('){
                    stack.push(c);
                }
                else if( c == ')'){
                    while(!stack.isEmpty() && stack.peek() != '('){
                        char operator =stack.pop();
                        sb.append(operator);
                    }
                    stack.pop();
                }
                else {
                    int precedenceValue = precedence.get(c);
                    if(!stack.isEmpty()) {
                        int stackPrecedenceValue = precedence.get(stack.peek());
                        while (!stack.isEmpty() && precedenceValue >= 0 && stackPrecedenceValue >=0 && precedenceValue <= stackPrecedenceValue) {
                            if (precedenceValue == precedence.get(stack.peek())) {
                                if (associativity.get(c) == 0) {
                                    break;
                                } else {
                                    char operator = stack.pop();
                                    sb.append(operator);
                                }
                            } else {
                                char operator = stack.pop();
                                sb.append(operator);
                            }
                            if(!stack.isEmpty()){
                                stackPrecedenceValue = precedence.get(stack.peek());
                            }
                        }
                    }
                    stack.push(c);
                }
            }
            else{
                sb.append(c);
            }
        }
        while (!stack.isEmpty()){
            char operator =stack.pop();
            sb.append(operator);
        }
        return sb.toString();
    }
    static void main(String[] args) {
        InfixToPostFix infixToPostFix = new InfixToPostFix();
        System.out.println(infixToPostFix.infixToPostFix("(*)"));
        System.out.println(infixToPostFix.infixToPostFix("A+B*C"));
        System.out.println(infixToPostFix.infixToPostFix("A+B*(C-D)"));
        System.out.println(infixToPostFix.infixToPostFix("A*(B+C)"));
        System.out.println(infixToPostFix.infixToPostFix("A+B-C"));
        System.out.println(infixToPostFix.infixToPostFix("A+B*C-D/E"));
        System.out.println(infixToPostFix.infixToPostFix("A^B^C"));
        System.out.println(infixToPostFix.infixToPostFix("A^B^C*D"));
        System.out.println(infixToPostFix.infixToPostFix(""));
        System.out.println(infixToPostFix.infixToPostFix(null));
        System.out.println(infixToPostFix.infixToPostFix("(A+B*C+D)"));
        System.out.println(infixToPostFix.infixToPostFix("A^B^C^D"));
        System.out.println(infixToPostFix.infixToPostFix("A^B*C"));
        System.out.println(infixToPostFix.infixToPostFix("A*(B+C)/(D-E)"));
        System.out.println(infixToPostFix.infixToPostFix("A+B*(C^D-E)"));
        /*
        * console o/p:
            *
            ABC*+
            ABCD-*+
            ABC+*
            AB+C-
            ABC*+DE/-
            ABC^^
            ABC^^D*


            ABC*+D+
            ABCD^^^
            AB^C*
            ABC+*DE-/
            ABCD^E-*+

         */
        System.out.println("Simplified Code :");
        System.out.println(infixToPostFix.infixToPostFixSimplified("(*)"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A+B*C"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A+B*(C-D)"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A*(B+C)"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A+B-C"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A+B*C-D/E"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A^B^C"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A^B^C*D"));
        System.out.println(infixToPostFix.infixToPostFixSimplified(""));
        System.out.println(infixToPostFix.infixToPostFixSimplified(null));
        System.out.println(infixToPostFix.infixToPostFixSimplified("(A+B*C+D)"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A^B^C^D"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A^B*C"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A*(B+C)/(D-E)"));
        System.out.println(infixToPostFix.infixToPostFixSimplified("A+B*(C^D-E)"));
    }

    /*
    * We should pop when:
    1. Stack-top precedence is greater than incoming precedence.
    2. OR both have equal precedence and the incoming operator is left-associative.
    * */
    private boolean shouldPop(char stackTop, char current) {
        int topPrecedence = precedence.get(stackTop);
        int currentPrecedence = precedence.get(current);

        if (topPrecedence > currentPrecedence) {
            return true;
        }

        return topPrecedence == currentPrecedence
                && associativity.get(current) == 1;
    }
    public String infixToPostFixSimplified(String infix) {
        if(infix ==null || infix.isEmpty())return "";
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            if (precedence.containsKey(c)) {
                if(c == '('){
                    stack.push(c);
                }
                else if( c == ')'){
                    while(!stack.isEmpty() && stack.peek() != '('){
                        sb.append(stack.pop());
                    }
                    stack.pop();
                }
                else {
                    /*
                    * We should stop when:
                        - The stack is empty.
                        - We reach an opening parenthesis.
                        - Stack-top has lower precedence.
                        - Equal precedence but incoming operator is right-associative.
                     */
                    while (!stack.isEmpty()
                            && stack.peek() != '('
                            && shouldPop(stack.peek(), c)) {

                        sb.append(stack.pop());
                    }
                    stack.push(c);
                }
            }
            else{
                sb.append(c);
            }
        }
        while (!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.toString();
    }
}


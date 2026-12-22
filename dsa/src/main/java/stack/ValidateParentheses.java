package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class ValidateParentheses {
    public boolean isValid(String str) {
        //MyStack<Character> stack = new MyStack<>();
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) return false;
                char topEle = stack.pop();
                switch (topEle) {
                    case '(':
                        if (c != ')') return false;
                        break;
                    case '[':
                        if (c != ']') return false;
                        break;
                    case '{':
                        if (c != '}') return false;
                        break;
                }

            }
        }
        return stack.isEmpty();
    }

    static void main() {
        ValidateParentheses v = new ValidateParentheses();
        System.out.println(v.isValid("()[]{}"));
        System.out.println(v.isValid("([)]"));
        System.out.println(v.isValid("{[]}"));
        System.out.println(v.isValid("()([]{})"));
        System.out.println(v.isValid("{[a][b][c]}"));
        System.out.println(v.isValid(""));
        System.out.println(v.isValid("("));
        System.out.println(v.isValid("]"));

    }
    /*
    * console o/p:
        true
        false
        true
        true
        true
        true
        false
        false
    * */

}
package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseStackUsingOnlyPushAndPop {
    private Deque<Character> reversedStack(Deque<Character> stack) {
        Deque<Character> tempStack = new ArrayDeque<>();
        if (stack.isEmpty()) return tempStack;
        while (!stack.isEmpty()) {
            tempStack.push(stack.pop());
        }
        return tempStack;
    }

    static void main() {
        ReverseStackUsingOnlyPushAndPop s = new ReverseStackUsingOnlyPushAndPop();
        Deque<Character> stack = new ArrayDeque<>();
        stack.push('3');
        stack.push('2');
        stack.push('1');
        System.out.println("Original Stack: "+stack+" top ele : "+stack.peek());
        Deque<Character> reverse = s.reversedStack(stack);
        System.out.println("Reversed Stack: "+reverse+" top ele : "+reverse.peek());

        System.out.println("Example 2:");
        stack = new ArrayDeque<>();
        stack.push('A');
        stack.push('B');
        stack.push('C');
        System.out.println("Original Stack: "+stack+" top ele : "+stack.peek());
        reverse = s.reversedStack(stack);
        System.out.println("Reversed Stack: "+reverse+" top ele : "+reverse.peek());

        System.out.println("Example 3:");
        stack = new ArrayDeque<>();
        stack.push('A');
        System.out.println("Original Stack: "+stack+" top ele : "+stack.peek());
        reverse = s.reversedStack(stack);
        System.out.println("Reversed Stack: "+reverse+" top ele : "+reverse.peek());

        System.out.println("Example 4:");
        stack = new ArrayDeque<>();
        System.out.println("Original Stack: "+stack+" top ele : "+stack.peek());
        reverse = s.reversedStack(stack);
        System.out.println("Reversed Stack: "+reverse+" top ele : "+reverse.peek());
    }
}

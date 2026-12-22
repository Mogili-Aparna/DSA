package stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
//Assuming no unary operators, and it's a valid expression.
public class EvalReversePostFixExp {
    HashSet<String> set;
    EvalReversePostFixExp(){
        set = new HashSet<>();
        set.add("+");
        set.add("-");
        set.add("*");
        set.add("/");
        set.add("%");
        set.add("^");
    }
    public int evalRPN(String[] tokens){
        if(tokens.length == 0) return 0;
        Deque<Integer> stack = new ArrayDeque<>();
        for(String token : tokens){
            if(!set.contains(token)) {
                int data = Integer.parseInt(token);
                stack.push(data);
            }
            else{
                int right = stack.pop();
                int left = stack.pop();
                switch(token){
                    case "+":
                        stack.push(left+right);
                        break;
                    case "-":
                        stack.push(left-right);
                        break;
                    case "*":
                        stack.push(left*right);
                        break;
                    case "/":
                        stack.push(left/right);
                        break;
                    case "%":
                        stack.push(left%right);
                        break;
                    case "^":
                        stack.push((int)Math.pow(left,right));
                        break;
                }
            }
        }
        return stack.peek();
    }

    static void main() {
        EvalReversePostFixExp evalReversePostFixExp = new EvalReversePostFixExp();
        System.out.println(evalReversePostFixExp.evalRPN(new String[]{"2","1","+","3","*"}));
        System.out.println(evalReversePostFixExp.evalRPN(new String[]{"5","2","-","4","*"}));
        System.out.println(evalReversePostFixExp.evalRPN(new String[]{"4","13","5","/","+"}));
        System.out.println(evalReversePostFixExp.evalRPN(new String[]{"10","6","9","3","+","-11","*","/","*","17","+","5","+"}));
        System.out.println(evalReversePostFixExp.evalRPN(new String[]{"18"}));
        System.out.println(evalReversePostFixExp.evalRPN(new String[]{}));

        /*
        *   9
            12
            6
            22
            18
            0
        */
    }
}

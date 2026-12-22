package stack;

public class IsPalindrome {
    public boolean isPalindrome(String str){
        if(str==null|| str.isEmpty() ||str.length()==1) return true;
        MyStack<Character> stack=new MyStack<>();
        int n =str.length();
        int i=0;
        for(;i<n/2;i++){
            stack.push(str.charAt(i));
        }
        if(n % 2 == 1){
            i++;
        }
        while(!stack.isEmpty() && i<n){
            if(stack.pop()!=str.charAt(i)) {
                return false;
            }
            i++;
        }
        return stack.isEmpty() && i==n;
    }

    static void main() {
        try {
            IsPalindrome isPalindrome = new IsPalindrome();
            System.out.println(isPalindrome.isPalindrome("12345"));
            System.out.println(isPalindrome.isPalindrome("123456"));
            System.out.println(isPalindrome.isPalindrome("12321"));
            System.out.println(isPalindrome.isPalindrome("123321"));
            System.out.println(isPalindrome.isPalindrome("1"));
            System.out.println(isPalindrome.isPalindrome(""));
            System.out.println(isPalindrome.isPalindrome(null));
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    /*
    * console o/p:
        false
        false
        true
        true
        true
        true
        true
* */
}

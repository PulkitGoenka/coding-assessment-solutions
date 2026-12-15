import java.util.Stack;

public class LongestValidParentheses {

    public static int findLongestValid(String s) {
        if (s == null || s.length() < 2) {
            return 0;
        }

        int maxLen = 0;
        Stack<Integer> indexStack = new Stack<>();
        indexStack.push(-1);

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                indexStack.push(i);
            } else {
                indexStack.pop();

                if (indexStack.isEmpty()) {
                    indexStack.push(i);
                } else {
                    int currentLen = i - indexStack.peek();
                    if (currentLen > maxLen) {
                        maxLen = currentLen;
                    }
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        String test1 = "(()";
        String test2 = ")()())";
        String test3 = "";

        System.out.println("Input: \"" + test1 + "\" -> Output: " + findLongestValid(test1));
        System.out.println("Input: \"" + test2 + "\" -> Output: " + findLongestValid(test2));
        System.out.println("Input: \"" + test3 + "\" -> Output: " + findLongestValid(test3));
    }
}

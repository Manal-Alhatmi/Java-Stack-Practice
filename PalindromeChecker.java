import java.util.Stack;

class PalindromeChecker {

    public boolean isPalindrome(String input) {
        String lowercased = input.toLowerCase();
        Stack<Character> stack = new Stack<>();

        // Push all characters of 'lowercased' onto the stack
        for (char c : lowercased.toCharArray()) {
            stack.push(c);
        }

        StringBuilder reversed = new StringBuilder();

        // Pop all characters from the stack and append to 'reversed'
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        // Compare 'lowercased' with the reversed string
        return lowercased.equals(reversed.toString());
    }
}

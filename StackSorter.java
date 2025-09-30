import java.util.Stack;

class StackSorter {

    public void sortStack(Stack<Integer> stack) {
        Stack<Integer> sortedStack = new Stack<>();

        while (!stack.isEmpty()) {
            int current = stack.pop();

            // Move elements from sortedStack back to stack if they are greater than current
            while (!sortedStack.isEmpty() && sortedStack.peek() > current) {
                stack.push(sortedStack.pop());
            }

            // Place current in its correct position
            sortedStack.push(current);
        }

        // Copy sorted elements back to original stack
        while (!sortedStack.isEmpty()) {
            stack.push(sortedStack.pop());
        }
    }
}

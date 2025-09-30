import java.util.Stack;

class StackManipulator {

    public Integer removeBottomElement(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return null;
        }

        Stack<Integer> tempStack = new Stack<>();

        // Move all elements from 'stack' to 'tempStack'
        while (!stack.isEmpty()) {
            tempStack.push(stack.pop());
        }

        // Pop the bottom element (now on top of tempStack)
        Integer bottomElement = tempStack.pop();

        // Move remaining elements back to 'stack' to restore original order
        while (!tempStack.isEmpty()) {
            stack.push(tempStack.pop());
        }

        return bottomElement;
    }
}

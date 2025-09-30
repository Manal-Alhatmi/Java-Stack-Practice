import java.util.Stack;

class TaskManager {

    public String getTaskSequence(Stack<String> tasks) {
        if (tasks.isEmpty()) {
            return "";
        }

        Stack<String> reversedStack = new Stack<>();

        // Move all elements from 'tasks' to 'reversedStack'
        while (!tasks.isEmpty()) {
            reversedStack.push(tasks.pop());
        }

        StringBuilder sequence = new StringBuilder();

        // Pop from 'reversedStack' to build the string
        while (!reversedStack.isEmpty()) {
            String task = reversedStack.pop();
            sequence.append(task);
            if (!reversedStack.isEmpty()) {
                sequence.append(" -> ");
            }
            // Restore original stack
            tasks.push(task);
        }

        return sequence.toString();
    }
}

// Declare two stacks: main stack and minimum stack

// Constructor:
    // Initialize both stacks

// Push function:
    // Push the given value into the main stack

    // If the minimum stack is empty:
        // Push the given value into the minimum stack

    // Otherwise:
        // Compare the given value with the current minimum
        // Push the smaller value into the minimum stack

// Pop function:
    // Remove the top element from the main stack
    // Remove the top element from the minimum stack

// Top function:
    // Return the top element of the main stack

// GetMin function:
    // Return the top element of the minimum stack


import java.util.Stack;

class MinStack {

    Stack<Integer> stack;
    Stack<Integer> minStack;

    public MinStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);

        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            minStack.push(Math.min(val, minStack.peek()));
        }
    }

    public void pop() {
        stack.pop();
        minStack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}

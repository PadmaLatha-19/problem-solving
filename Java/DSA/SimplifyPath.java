// Create an empty stack to store directory names

// Split the given path using "/" as the delimiter

// Traverse each component of the path

    // If the component is empty or ".":
        // Skip the current component

    // Else if the component is "..":
        // Check whether the stack is not empty
        // Remove the top element from the stack

    // Otherwise:
        // Push the component into the stack

// Join all the stack elements using "/"

// Add "/" at the beginning of the resulting string

// Return the simplified canonical path
import java.util.Stack;

class Solution {
    public String simplifyPath(String path) {

        Stack<String> stack = new Stack<>();

        String[] parts = path.split("/");

        for (String part : parts) {

            if (part.equals("") || part.equals(".")) {
                continue;
            }

            else if (part.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            else {
                stack.push(part);
            }
        }

        return "/" + String.join("/", stack);
    }
}


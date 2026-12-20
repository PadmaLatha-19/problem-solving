// Initialize total trapped water to 0

// Traverse every element in the array

    // Find the maximum height on the left

    // Find the maximum height on the right

    // Find the minimum of both maximum heights

    // Subtract the current building height

    // Add the trapped water to the total

// Return the total trapped water

//brute force approach

class Solution {
    public int trap(int[] height) {
        int total = 0;
        int n = height.length;

        for (int i = 0; i < n; i++) {

            int leftMax = 0;
            int rightMax = 0;

            for (int j = 0; j <= i; j++) {
                leftMax = Math.max(leftMax, height[j]);
            }

            for (int j = i; j < n; j++) {
                rightMax = Math.max(rightMax, height[j]);
            }

            total += Math.min(leftMax, rightMax) - height[i];
        }

        return total;
    }
}

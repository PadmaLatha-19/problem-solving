// Initialize left pointer to the first index

// Initialize right pointer to the last index

// Initialize leftMax and rightMax to 0

// Initialize total trapped water to 0

// While left pointer is less than or equal to right pointer

    // Update leftMax using the current left building

    // Update rightMax using the current right building

    // If leftMax is less than or equal to rightMax

        // Calculate water using leftMax - height[left]

        // Add the water to the total

        // Increment the left pointer

    // Otherwise

        // Calculate water using rightMax - height[right]

        // Add the water to the total

        // Decrement the right pointer

// Return the total trapped water


class Solution {
    public int trap(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;
        int total = 0;

        while (left <= right) {

            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);

            if (leftMax <= rightMax) {

                total += leftMax - height[left];
                left++;

            } else {

                total += rightMax - height[right];
                right--;
            }
        }

        return total;
    }
}

import java.util.Stack;

class Solution {
    public boolean find132pattern(int[] nums) {
        int n = nums.length;
        Stack<Integer> stack = new Stack<>();
        int third = Integer.MIN_VALUE; // Tracks the best "2" found so far

        // Scan from right to left so "k" comes after "j", and "j" comes after "i"
        for (int i = n - 1; i >= 0; i--) {
            // If current element is a valid "1" smaller than our best "2"
            if (nums[i] < third) {
                return true;
            }

            // While current element is greater than stack top, stack top becomes a candidate "2"
            while (!stack.isEmpty() && nums[i] > stack.peek()) {
                third = stack.pop();
            }

            // Push current element as a candidate "3" (or future "2")
            stack.push(nums[i]);
        }

        return false;
    }
}
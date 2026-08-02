// PROBLEM: Rotate Array to the Right by K Positions
// SOURCE: LeetCode #189
// PATTERN: Array Traversal
// APPROACH: Store the last k elements in a temporary array, shift the remaining
// elements k positions to the right, then place the stored elements at the beginning.
// TIME: O(n)

class Solution {
    public void rotate(int[] nums, int k) {

        k = k % nums.length;

        if (k == 0) return;

        int[] store = new int[k];

        // Store last k elements
        for (int i = 0; i < k; i++) {
            store[i] = nums[nums.length - k + i];
        }

        // Shift remaining elements right
        for (int i = nums.length - k - 1; i >= 0; i--) {
            nums[i + k] = nums[i];
        }

        // Copy stored elements
        for (int i = 0; i < k; i++) {
            nums[i] = store[i];
        }
    }
}
// PROBLEM: Rotate Array to the Left by K Positions
// SOURCE: Striver Sheet - Arrays
// PATTERN: Array Traversal
// APPROACH: Store the first k elements in a temporary array, shift the remaining
// elements k positions to the left, then place the stored elements at the end.
// TIME: O(n)

class Solution {
    public void rotateArray(int[] nums, int k) {

        k = k % nums.length;

        if (k == 0) {
            return;
        }

        int[] store = new int[k];

        // Store first k elements
        for (int i = 0; i < k; i++) {
            store[i] = nums[i];
        }

        // Shift remaining elements left by k positions
        int index = 0;
        while (index + k < nums.length) {
            nums[index] = nums[index + k];
            index++;
        }

        // Copy stored elements to the end
        int tempIndex = 0;
        for (int i = nums.length - k; i < nums.length; i++) {
            nums[i] = store[tempIndex];
            tempIndex++;
        }
    }
}
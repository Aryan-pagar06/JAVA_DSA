// PROBLEM: Rotate Array to the Left by One
// SOURCE: Striver A2Z DSA Sheet - Arrays
// PATTERN: Array Traversal 
// APPROACH: Store the first element, shift all remaining elements one position
// to the left, and place the stored element at the last index.
// TIME: O(n)
// SPACE: O(1)

class Solution {
    public void rotateArrayByOne(int[] nums) {
       int temp = nums[0];
       for (int i = 0; i < nums.length - 1; i++) {
       nums[i] = nums[i + 1];
        }
    nums[nums.length - 1] = temp;
    }
}

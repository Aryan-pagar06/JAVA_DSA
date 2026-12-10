// PROBLEM: Find the Second Largest Element in an Array
// SOURCE: Striver Sheet - Arrays
// APPROACH: Traverse the array once while maintaining the largest and second largest distinct elements. Whenever a new largest element is found, update the second largest with the previous largest.
// TIME: O(n)

class Solution {
    public int secondLargestElement(int[] nums) {
        int max = nums[0];
        int secondmax = Integer.MIN_VALUE;
        for(int i = 1; i<nums.length; i++) {
            if(nums[i] > max) {
                secondmax = max;
                max = nums[i];
            } else if (nums[i] > secondmax && nums[i] != max) {
                secondmax = nums[i];
            }
        }
        if(secondmax == Integer.MIN_VALUE) {
            return -1;
        }
        return secondmax;
    }
}
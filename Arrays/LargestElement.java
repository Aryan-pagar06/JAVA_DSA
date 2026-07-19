// PROBLEM: Find the Largest Element in an Array
// SOURCE: Striver Sheet - Arrays
// APPROACH: Assume the first element is the largest, traverse the array, and update the index whenever a larger element is found.
// TIME: O(n)

class Solution {
    public int largestElement(int[] nums) {
    int max = 0;
    for(int i=1; i<nums.length; i++) {
       if(nums[max] < nums[i]) {
        max = i;
       }
    }
    return nums[max];
    }
}
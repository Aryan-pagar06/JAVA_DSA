// PROBLEM: Max Consecutive Ones
// SOURCE: LeetCode #485 | Striver sheet - Arrays
// PATTERN: Array Traversal
// APPROACH: Traverse the array while counting consecutive 1s. Reset the current
// count whenever a 0 is encountered and continuously update the maximum streak.
// TIME: O(n)
// SPACE: O(1)

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxSeq = 0;
        int currentSeq = 0;
        for(int i = 0; i<nums.length; i++) {
            if(nums[i] == 1) {
                currentSeq ++;
            } else {
                currentSeq = 0;
            }
            if(maxSeq < currentSeq) {
                maxSeq = currentSeq;
            }
        }
        return maxSeq;
    }
}
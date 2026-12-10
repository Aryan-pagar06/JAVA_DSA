// PROBLEM: Longest Continuous Increasing Subsequence (LCIS)
// SOURCE: LeetCode #674
// APPROACH: Traverse the array once while maintaining the current increasing streak
// and the maximum streak found so far. Extend the streak if the current element
// is greater than the previous one; otherwise, reset the streak to 1.
// TIME: O(n)

class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int currentStreak = 1;
        int maxStreak = 1;
        if(nums.length == 0) {
            return 0;
        }
        if(nums.length == 1) {
            return 1;
        }
        for(int i = 0; i<nums.length - 1; i++) {
            int current = nums[i];
            int next = nums[i+1];
            if(current < next) {
                currentStreak ++;
            } else {
                currentStreak = 1;
            }
            if(maxStreak < currentStreak) {
                maxStreak = currentStreak;
            }
        }
        return maxStreak;
    }
}

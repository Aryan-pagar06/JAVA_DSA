// PROBLEM: Move Zeroes to end
// SOURCE: LeetCode #283 | Striver Sheet - Arrays
// APPROACH: Two pointers - find first zero, swap with non-zero
// TIME: O(n)

class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0;
        int counter = 0;
        boolean foundZero = false;
        while ( counter < nums.length) {
            if(nums[counter] == 0) {
                i = counter;
                foundZero = true;
                break;
            }
            counter++;
        }
        if(!foundZero) return;
       int j = i + 1;
        while(j < nums.length) {
            if(nums[i] == 0 && nums[j] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j++;
            } else {
                j++;
            }
        }
    }
}
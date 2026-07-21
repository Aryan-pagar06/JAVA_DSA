// PROBLEM: Remove Duplicates from Sorted Array
// SOURCE: LeetCode #26 | Striver Sheet - Arrays
// APPROACH: Two pointers - track unique position
// TIME: O(n)

class Solution {
    public int removeDuplicates(int[] nums) {
      int index = 1;
      int current = 0;
      int next = 1;
      int unique = 1;
      for(int i = 0; i<nums.length - 1; i++) {
        if(nums[current] == nums[next]) {
            next ++;
        } else {
            nums[index] = nums[next];
            index ++;
            current ++;
            next ++;
            unique ++;
        }
      }  
      return unique;
    }
}
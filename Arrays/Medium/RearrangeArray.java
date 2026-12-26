// PROBLEM: Rearrange Array Elements by Sign
// SOURCE: LeetCode #2149 | Striver Sheet - Arrays (Medium)
// APPROACH: New array, two pointers: positives at even indices, negatives at odd indices
// TIME: O(n) | SPACE: O(n)

//Note to self - If there arent equal positive and negative just separate them in 2 different arrays 
//               and merge them one by one and using if else check which are more and add it at the 
//               end of answer array

class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] answer = new int[nums.length];
        int j = 0;
        int k = 1;
        for(int i = 0; i<nums.length; i++) {
            if(nums[i] > 0) {
                answer[j] = nums[i];
                j = j + 2;
            } else {
                answer[k] = nums[i];
                k = k + 2;
            }
        }
        return answer;
    }
}
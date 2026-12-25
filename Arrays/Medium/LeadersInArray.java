// PROBLEM: Leaders in an Array (element strictly greater than everything to its right)
// SOURCE: Striver Sheet - Arrays (Medium) | Leetcode #1762
// APPROACH: Repeatedly find the last max in the remaining array, add it, continue after it
// TIME: O(n^2) worst case | SPACE: O(1) extra


class Solution {
    public List<Integer> leaders(int[] nums) {
        List<Integer> answer = new ArrayList<>();
        int index = 0;
        while (index < nums.length) {
            int max = nums[index];
            int count = index;
            for (int i = index; i < nums.length; i++) {
                if (nums[i] > max) {
                    max = nums[i];
                    count = i;
                }
            }
            answer.add(max);
            index = count + 1;
        }
        return answer;
    }
}





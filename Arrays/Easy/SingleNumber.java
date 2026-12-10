// PROBLEM: Single Number
// SOURCE: LeetCode #136 | Striver sheet - Arrays
// PATTERN: Bit Manipulation (XOR)
// APPROACH: Traverse the array and XOR all elements. Since every duplicate
// number cancels itself out (a ^ a = 0), only the unique element remains.
// TIME: O(n)
// SPACE: O(1)

class Solution {
    public int singleNumber(int[] nums) {
        int xor = 0;
        for(int n : nums) {
            xor = xor ^ n;
        }
        return xor;
    }
}
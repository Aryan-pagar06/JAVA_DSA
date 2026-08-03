// PROBLEM: Missing Number
// SOURCE: Striver A2Z DSA Sheet - Arrays
// PATTERN: Math (Sum Formula)
// APPROACH: Calculate the expected sum of numbers from 0 to n using the sum formula.
// Then calculate the actual sum of the array elements. The difference between
// the expected sum and the actual sum is the missing number.
// TIME: O(n)
// SPACE: O(1)

class Solution {
    public int missingNumber(int[] nums) {
        int Finalsum = ((nums.length)*(nums.length + 1))/2;
        int sum = 0;
        for(int i : nums) {
            sum = sum + i;
        }
        return Finalsum - sum;
    }
}
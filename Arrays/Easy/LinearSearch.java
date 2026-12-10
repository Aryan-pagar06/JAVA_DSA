// PROBLEM: Linear search
// SOURCE: Striver Sheet - Arrays
// APPROACH: Traverse array and return if the target is found
// TIME: O(n)

class Solution {
    public int linearSearch(int nums[], int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        return -1;
    }
}

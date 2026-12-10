// PROBLEM: Majority Element (> n/2)
// SOURCE: LeetCode #169 | Striver Sheet - Arrays (Medium)
// APPROACH 1: HashMap frequency count. Time O(n), Space O(n)
// APPROACH 2 (optimal): Moore's voting + verification pass. Time O(n), Space O(1)

import java.util.*;

class Solution {

    // Approach 1: HashMap
    public int majorityElementHashMap(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > nums.length / 2) {
                return entry.getKey();
            }
        }
        return 0;
    }

    // Approach 2: Moore's Voting Algorithm
    // When count hits 0, the current element becomes the new candidate.
    // i-- makes the loop re-count it as the first vote for that candidate.
    public int majorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 0;
        int total = 0;
        for (int i = 0; i < nums.length; i++) {
            if (candidate == nums[i]) {
                count++;
            } else {
                count--;
            }
            if (count == 0) {
                candidate = nums[i];
                i--;
            }
        }
        for (int n : nums) {
            if (n == candidate) total++;
        }
        return total > nums.length / 2 ? candidate : 0;
    }
}
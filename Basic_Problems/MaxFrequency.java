// PROBLEM: Find most frequent element (smallest if tie)
// SOURCE: Striver Sheet - Basics | LeetCode #1838
// APPROACH: HashMap for frequency count, find smallest element with max frequency
// TIME: O(n)

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int mostFrequentElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>(); // <Number, Frequency>
        
        // Step 1 - count frequencies
        for (int n : nums) {
            if (map.containsKey(n)) {
                map.put(n, map.get(n) + 1);
            } else {
                map.put(n, 1);
            }
        }
        
        // Step 2 - find max frequency
        int maxFreq = Collections.max(map.values());
        
        // Step 3 - find smallest element with max frequency
        int result = Integer.MAX_VALUE;
        for (int number : map.keySet()) {
            if (map.get(number) == maxFreq) {
                result = Math.min(result, number);
            }
        }
        
        return result;
    }
}
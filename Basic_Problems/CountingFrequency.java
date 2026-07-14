// PROBLEM: Count frequency of elements in an array
// SOURCE: Striver Sheet - Basics 
// APPROACH:
// 1. Count frequencies using HashMap.
// 2. Convert each map entry into a List<Integer>.
// 3. Store all rows in List<List<Integer>>.
// TIME: O(n)

import java.util.*;

class Solution {
    public List<List<Integer>> countFrequencies(int[] nums) {
        HashMap <Integer, Integer> frequency = new HashMap<>(); 
        for(int i : nums) {
            if(frequency.containsKey(i)) {
                frequency.put(i, frequency.get(i) + 1);
            } else {
                frequency.put(i, 1);
            }
        }
        List<List<Integer>> result = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
           List <Integer> row = new ArrayList<>();
           row.add(entry.getKey());
           row.add(entry.getValue());
           result.add(row);
        }
        return result;
    }
}
// PROBLEM: Check if an ArrayList is Sorted
// SOURCE: Striver Sheet - Arrays
// APPROACH: Traverse the ArrayList once and compare every adjacent pair.
// If any element is greater than the next element, return false immediately.
// If no such pair is found, the ArrayList is sorted.
// TIME: O(n)

import java.util.*;

class Solution {
    public boolean isSorted(ArrayList<Integer> nums) {

        for(int i = 0; i<nums.size() - 1; i++) {
           int current = nums.get(i);
           int next = nums.get(i + 1);
           if(current > next) {
              return false;
           }
        }
        return true;
    }
}
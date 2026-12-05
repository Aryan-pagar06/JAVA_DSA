// PROBLEM: Intersection of two sorted arrays
// SOURCE: Striver Sheet - Arrays
// APPROACH: Two pointers, advance the smaller; on a match, add and advance both
// TIME: O(n + m)

class Solution {
    public int[] intersectionArray(int[] nums1, int[] nums2) {
        int[] arr = new int[nums1.length + nums2.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while(i < nums1.length && j < nums2.length) {
            if(nums1[i] > nums2[j]) {
                j++;
            } else if (nums1[i] < nums2[j]) {
                i++;
            } else {
                arr[k] = nums1[i];
                i++;
                j++;
                k++;
            }
        }
    return Arrays.copyOf(arr, k);
    }
}
// PROBLEM: Union of Two Sorted Arrays
// SOURCE: Striver A2Z DSA Sheet - Arrays
// PATTERN: Two Pointers
// APPROACH: Traverse both sorted arrays using two pointers. Insert the smaller
// element into the union array if it is not already present. If both elements
// are equal, insert it once and move both pointers.
// TIME: O(n + m)
// SPACE: O(n + m)

class Solution {
    public int[] unionArray(int[] nums1, int[] nums2) {

        int i = 0;
        int j = 0;
        int k = 0;

        int[] union = new int[nums1.length + nums2.length];

        while (i < nums1.length && j < nums2.length) {

            if (nums1[i] < nums2[j]) {

                if (k == 0 || union[k - 1] != nums1[i]) {
                    union[k] = nums1[i];
                    k++;
                }
                i++;

            } else if (nums1[i] > nums2[j]) {

                if (k == 0 || union[k - 1] != nums2[j]) {
                    union[k] = nums2[j];
                    k++;
                }
                j++;

            } else {

                if (k == 0 || union[k - 1] != nums1[i]) {
                    union[k] = nums1[i];
                    k++;
                }

                i++;
                j++;
            }
        }

        while (i < nums1.length) {

            if (k == 0 || union[k - 1] != nums1[i]) {
                union[k] = nums1[i];
                k++;
            }

            i++;
        }

        while (j < nums2.length) {

            if (k == 0 || union[k - 1] != nums2[j]) {
                union[k] = nums2[j];
                k++;
            }

            j++;
        }

        return java.util.Arrays.copyOf(union, k);
    }
}
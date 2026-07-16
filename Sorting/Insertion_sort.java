// PROBLEM: Sort an array using Insertion Sort
// SOURCE: Striver Sheet - Sorting Techniques - I
// APPROACH: Insert each element into its correct position in the already sorted left portion of the array.
// TIME: O(n²) average/worst, O(n) best

class Insertion_sort {
    public int[] insertionSort(int[] nums) {
       for(int i=0; i<nums.length; i++) {
        int j = i;
        while(j>0 && nums[j-1] > nums[j]) {
           int temp = nums[j-1];
           nums[j-1] = nums[j];
           nums[j] = temp;
           j--;
        }
       }
       return nums;
    }
}
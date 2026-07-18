// PROBLEM: Sort an array using Quick Sort
// SOURCE: Striver Sheet - Sorting Techniques - II
// APPROACH: Choose the first element as the pivot, partition the array so that elements smaller than the pivot are on the left and larger elements are on the right, then recursively sort both partitions.
// TIME: O(n log n) average, O(n²) worst case

class Solution {
    public int[] quickSort(int[] nums) {
        quickSort(nums, 0, nums.length -1 ); 
        return nums;
    }

    private void quickSort(int[] arr, int low, int high) {
      if(low < high) {
        int partition = partition(arr, low, high);
        quickSort(arr, low, partition -1);
        quickSort(arr, partition + 1, high);
      }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low;
        int j = high;
        while(i < j) {
            while(arr[i] <= pivot && i < high) {
                i++;
            }
            while(arr[j] > pivot && j > low) {
                j--;
            }
            if(i < j) {
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        int temp = arr[j];
        arr[j] = arr[low];
        arr[low] = temp;
        return j;
    }
}


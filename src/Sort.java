
class Solution {
    public int[] sortArray(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
        return nums;
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {

            int piv = ajratish(arr, low, high);
            quickSort(arr, low, piv - 1);
            quickSort(arr, piv + 1, high);
        }
    }
    private int ajratish(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                almashtr(arr, i, j);
            }
        }

        almashtr(arr, i + 1, high);
        return i + 1;
    }

    private void almashtr(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
// Kamarre Hicks
import java.util.Scanner;
 
public class CMSC401_A2 {
 
    /**
     * Partitions the subarray arr[lo..hi] around a pivot chosen as arr[hi].
     * Elements less than pivot go left, greater go right.
     * Returns the final index of the pivot.
     */
    static int partition(int[] arr, int lo, int hi) {
        int pivot = arr[hi];
        int i = lo - 1;
 
        for (int j = lo; j < hi; j++) {
            if (arr[j] <= pivot) {
                i++;
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        // Place pivot in its correct position
        int tmp = arr[i + 1];
        arr[i + 1] = arr[hi];
        arr[hi] = tmp;
 
        return i + 1;
    }
 
    /**
     * Quickselect: finds the k-th smallest element (0-indexed) in arr[lo..hi]
     * in O(n) average time without full sorting.
     */
    static int quickselect(int[] arr, int lo, int hi, int k) {
        if (lo == hi) return arr[lo];
 
        // Use median-of-three pivot to reduce worst-case likelihood
        int mid = lo + (hi - lo) / 2;
        // Sort lo, mid, hi by value, then use arr[mid] as pivot placed at arr[hi]
        if (arr[lo] > arr[mid]) { int t = arr[lo]; arr[lo] = arr[mid]; arr[mid] = t; }
        if (arr[lo] > arr[hi])  { int t = arr[lo]; arr[lo] = arr[hi];  arr[hi] = t; }
        if (arr[mid] > arr[hi]) { int t = arr[mid]; arr[mid] = arr[hi]; arr[hi] = t; }
        // Move median-of-three pivot to hi for partition
        int t = arr[mid]; arr[mid] = arr[hi]; arr[hi] = t;
 
        int pivotIndex = partition(arr, lo, hi);
 
        if (pivotIndex == k) {
            return arr[pivotIndex];
        } else if (k < pivotIndex) {
            return quickselect(arr, lo, pivotIndex - 1, k);
        } else {
            return quickselect(arr, pivotIndex + 1, hi, k);
        }
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            y[i] = sc.nextInt();
        }
 
        // The optimal position is the median of y-coordinates.
        // For even n, either of the two middle values is valid; we pick the lower median.
        int medianIndex = (n - 1) / 2;
        int result = quickselect(y, 0, n - 1, medianIndex);
 
        System.out.println(result);
    }
}

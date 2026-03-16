// Kamarre Hicks

import java.util.*;
import java.io.*;

public class CMSC401_A2 {

    // Partition array around a pivot (like QuickSort), returns pivot's final index
    static int partition(int[] arr, int left, int right) {
        // Use median-of-three to pick a good pivot and reduce worst-case chance
        int mid = left + (right - left) / 2;
        // Sort left, mid, right then use mid as pivot
        if (arr[left] > arr[mid])  { int t = arr[left]; arr[left] = arr[mid]; arr[mid] = t; }
        if (arr[left] > arr[right]){ int t = arr[left]; arr[left] = arr[right]; arr[right] = t; }
        if (arr[mid]  > arr[right]){ int t = arr[mid];  arr[mid] = arr[right]; arr[right] = t; }

        int pivot = arr[mid];

        // Move pivot out of the way to second-to-last position
        int t = arr[mid]; arr[mid] = arr[right - 1]; arr[right - 1] = t;
        int pivotPos = right - 1;

        int i = left, j = right - 1;
        while (true) {
            while (arr[++i] < pivot);
            while (arr[--j] > pivot);
            if (i >= j) break;
            int tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
        }
        // Restore pivot
        int tmp = arr[i]; arr[i] = arr[pivotPos]; arr[pivotPos] = tmp;
        return i;
    }

    // QuickSelect: find the k-th smallest element (0-indexed) in arr[left..right]
    static int quickSelect(int[] arr, int left, int right, int k) {
        if (left == right) return arr[left];

        // Fall back to simple partition for tiny subarrays
        if (right - left < 3) {
            Arrays.sort(arr, left, right + 1); // tiny range, negligible cost
            return arr[k];
        }

        int pivotIndex = partition(arr, left, right);

        if (k == pivotIndex) {
            return arr[pivotIndex];
        } else if (k < pivotIndex) {
            return quickSelect(arr, left, pivotIndex - 1, k);
        } else {
            return quickSelect(arr, pivotIndex + 1, right, k);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            y[i] = Integer.parseInt(br.readLine().trim());
        }

        // The median minimizes sum of absolute deviations
        // For n elements, the lower median is at index (n-1)/2
        int medianIndex = (n - 1) / 2;
        int result = quickSelect(y, 0, n - 1, medianIndex);

        System.out.println(result);
    }
}

// Kamarre Hicks

import java.util.*;
import java.io.*;

public class CMSC401_A2 {

    // Partition around pivot (Lomuto-style with random pivot)
    static int partition(int[] arr, int lo, int hi, Random rand) {
        // Pick a random pivot to avoid worst-case O(n^2) on sorted input
        int pivotIdx = lo + rand.nextInt(hi - lo + 1);
        int pivot = arr[pivotIdx];

        // Swap pivot to end
        arr[pivotIdx] = arr[hi];
        arr[hi] = pivot;

        int store = lo;
        for (int i = lo; i < hi; i++) {
            if (arr[i] <= pivot) {
                int tmp = arr[store];
                arr[store] = arr[i];
                arr[i] = tmp;
                store++;
            }
        }
        // Swap pivot into its final position
        int tmp = arr[store];
        arr[store] = arr[hi];
        arr[hi] = tmp;

        return store;
    }

    // Quickselect: find the element that would be at index k in sorted order
    static int quickselect(int[] arr, int lo, int hi, int k, Random rand) {
        if (lo == hi) return arr[lo];

        int pivotPos = partition(arr, lo, hi, rand);

        if (k == pivotPos) {
            return arr[pivotPos];
        } else if (k < pivotPos) {
            return quickselect(arr, lo, pivotPos - 1, k, rand);
        } else {
            return quickselect(arr, pivotPos + 1, hi, k, rand);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        int[] y = new int[n];

        for (int i = 0; i < n; i++) {
            y[i] = Integer.parseInt(br.readLine().trim());
        }

        // The median (lower median) minimizes sum of absolute distances
        // For n elements, the median is at index (n-1)/2 in 0-based sorted order
        int medianIndex = (n - 1) / 2;
        Random rand = new Random();

        int result = quickselect(y, 0, n - 1, medianIndex, rand);
        System.out.println(result);
    }
}

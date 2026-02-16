//Find the Kth Largest Element in an Array

import java.util.Arrays;

public class largest {
    public static void main(String[] args) {
        int[] arr = {3, 2, 1, 5, 6, 4};
        int k = 2;

        Arrays.sort(arr);
        int kthLargest = arr[arr.length - k];

        System.out.println(k + "th Largest Element: " + kthLargest);
    }
}

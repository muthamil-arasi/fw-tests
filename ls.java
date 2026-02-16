//Find the Largest and Smallest Element in an Array

public class ls {
    public static void main(String[] args) {
        int[] arr = {10, 5, 8, 20, 3};

        int smallest = arr[0];
        int largest = arr[0];

        for (int num : arr) {
            if (num < smallest)
                smallest = num;
            if (num > largest)
                largest = num;
        }

        System.out.println("Smallest: " + smallest);
        System.out.println("Largest: " + largest);
    }
}

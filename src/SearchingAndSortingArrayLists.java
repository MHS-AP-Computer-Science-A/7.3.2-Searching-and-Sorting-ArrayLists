import java.util.ArrayList;

public class SearchingAndSortingArrayLists {

    // Modify this method to Linear Search an ArrayList
    public static void linearSearch1(int[] arr, int toFind) {
        boolean isFound = false;

        for (int i = 0; i < arr.length; i++) {
            if (toFind == arr[i]) {
                isFound = true;
                System.out.println(toFind + " found at position " + i);
            }
        }

        if (!isFound) {
            System.out.println(toFind + " was not found.");
        }
    }

    // Modify thie method to Selection Sort an ArrayList
    public static void selectionSortDecsending(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    // Modify this method to Insertion Sort and ArrayList
    public static void insertionSortAscending(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    // Modify this method to binary search an ArrayList
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1; // not found
    }

    public static void main(String[] args) throws Exception {
        ArrayList<Integer> numbers = new ArrayList<Integer>();

        // Add 10 random values between -10 and 10
        for (int i = 0; i < 20; i++) {
            int value = (int) (Math.random() * 20);
            numbers.add(value);
        }

        // Display original list
        System.out.println("Original list:");
        System.out.println(numbers);

        // Display results of searching for 10
        System.out.println("\nSearching for 10:");
        // linearSearch1(numbers, 10);

        // Display results of Selection Sort (descending)
        System.out.println("\nAfter Selection Sort:");
        // selectionSortDecsending(numbers);
        System.out.println(numbers);

        // Display results of Insertion Sort (ascending)
        System.out.println("\nAfter Insertion Sort:");
        // insertionSortAscending(numbers);
        System.out.println(numbers);

        // Display results of Binary Search for 10
        System.out.println("\nBinary Searching for 10:");
        int result = 0;
        // result = binarySearch(numbers, 10);
        if (result > -1)
            System.out.println("10 was found at position " + result);
        else
            System.out.println("10 was not found");

    }
}

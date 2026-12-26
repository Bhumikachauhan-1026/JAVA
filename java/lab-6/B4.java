import java.util.Arrays;

class A {
    // Array with 5 elements
    private int[] arr = {10, 25, 5, 40, 15};

    // Method to sort the array
    public void sortArray() {
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }

    // Method to search an element in the array
    public void searchArray(int key) {
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element " + key + " found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Element " + key + " not found in the array.");
        }
    }

    // Method to calculate sum of array elements
    public void sumArray() {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        System.out.println("Sum of Array Elements: " + sum);
    }

    // Method to calculate average of array elements
    public void avgArray() {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        double avg = (double) sum / arr.length;
        System.out.println("Average of Array Elements: " + avg);
    }
}

// Main class to test
public class B4{
    public static void main(String[] args) {
        A obj = new A();

        // Call all methods
        obj.sortArray();
        obj.searchArray(25);  // Example search
        obj.sumArray();
        obj.avgArray();
    }
}
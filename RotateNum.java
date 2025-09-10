import java.util.Scanner;

public class RotateNum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rotations: ");
        int rotations = sc.nextInt();

        // Handle rotations > n
        rotations = rotations % n;

        System.out.println("Original Array:");
        printArray(arr);

        // Efficient right rotation using reversal algorithm
        reverse(arr, 0, n - 1);            // Step 1: Reverse whole array
        reverse(arr, 0, rotations - 1);    // Step 2: Reverse first 'rotations' elements
        reverse(arr, rotations, n - 1);    // Step 3: Reverse remaining elements

        System.out.println("Array after " + rotations + " right rotations:");
        printArray(arr);

        sc.close();
    }

    // Helper function to reverse part of an array
    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    // Helper function to print array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

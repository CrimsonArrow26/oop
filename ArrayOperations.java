import java.util.Scanner;

public class ArrayOperations {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: "); int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.println("\nArray elements are:");
        for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");

        int max = arr[0], min = arr[0], sum = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
            sum += arr[i];
        }
        double average = (double) sum / n;

        System.out.println("\n\nMaximum element: " + max);
        System.out.println("Minimum element: " + min);
        System.out.println("Sum of elements: " + sum);
        System.out.println("Average of elements: " + average);

        System.out.print("\nEnter element to search: ");
        int search = sc.nextInt(); boolean found = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == search) {
                System.out.println("Element found at index: " + i);
                found = true; break;
            }
        }
        if (!found) System.out.println("Element not found in the array.");
        sc.close();
    }
}

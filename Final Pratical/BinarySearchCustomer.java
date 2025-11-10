import java.util.Scanner;
import java.util.Arrays;

public class BinarySearchCustomer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customer accounts: ");
        int n = sc.nextInt();

        int[] customerIDs = new int[n];

        System.out.println("Enter " + n + " customer account IDs:");
        for (int i = 0; i < n; i++) {
            customerIDs[i] = sc.nextInt();
        }

        
        Arrays.sort(customerIDs);

        System.out.print("Enter Customer Account ID to search: ");
        int key = sc.nextInt();

        int result = binarySearch(customerIDs, key);

        if (result == -1)
            System.out.println("Customer Account ID " + key + " not found.");
        else
            System.out.println("Customer Account ID " + key + " found at position " + (result + 1) + " in sorted list.");

        sc.close();
    }

    
    public static int binarySearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == key)
                return mid; 
            else if (arr[mid] < key)
                low = mid + 1; 
            else
                high = mid - 1; 
        }
        return -1; 
    }
}

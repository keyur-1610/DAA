public class BinarySearch {

  /**
   * Iterative Binary Search
   * Searches for a target value in a sorted array
   * 
   * @param arr    sorted array of integers
   * @param target value to search for
   * @return index of target if found, -1 otherwise
   *         Time Complexity: O(log n)
   *         Space Complexity: O(1)
   */
  public static int binarySearchIterative(int[] arr, int target) {
    int left = 0;
    int right = arr.length - 1;

    while (left <= right) {
      int mid = left + (right - left) / 2; // Avoid integer overflow

      if (arr[mid] == target) {
        return mid; // Target found
      } else if (arr[mid] < target) {
        left = mid + 1; // Search right half
      } else {
        right = mid - 1; // Search left half
      }
    }

    return -1; // Target not found
  }

  /**
   * Recursive Binary Search
   * Searches for a target value in a sorted array using recursion
   * 
   * @param arr    sorted array of integers
   * @param target value to search for
   * @param left   starting index
   * @param right  ending index
   * @return index of target if found, -1 otherwise
   *         Time Complexity: O(log n)
   *         Space Complexity: O(log n) due to recursion stack
   */
  public static int binarySearchRecursive(int[] arr, int target, int left, int right) {
    if (left > right) {
      return -1; // Target not found
    }

    int mid = left + (right - left) / 2;

    if (arr[mid] == target) {
      return mid; // Target found
    } else if (arr[mid] < target) {
      return binarySearchRecursive(arr, target, mid + 1, right); // Search right half
    } else {
      return binarySearchRecursive(arr, target, left, mid - 1); // Search left half
    }
  }

  /**
   * Wrapper method for recursive binary search
   */
  public static int binarySearchRecursive(int[] arr, int target) {
    return binarySearchRecursive(arr, target, 0, arr.length - 1);
  }

  public static void main(String[] args) {
    int[] arr = { 2, 5, 8, 12, 16, 23, 38, 45, 56, 67, 78 };

    System.out.println("Array: ");
    for (int num : arr) {
      System.out.print(num + " ");
    }
    System.out.println("\n");

    // Test iterative binary search
    System.out.println("--- Iterative Binary Search ---");
    int target1 = 23;
    int result1 = binarySearchIterative(arr, target1);
    System.out.println("Search for " + target1 + ": " + (result1 != -1 ? "Found at index " + result1 : "Not found"));

    int target2 = 50;
    int result2 = binarySearchIterative(arr, target2);
    System.out.println("Search for " + target2 + ": " + (result2 != -1 ? "Found at index " + result2 : "Not found"));

    // Test recursive binary search
    System.out.println("\n--- Recursive Binary Search ---");
    int target3 = 12;
    int result3 = binarySearchRecursive(arr, target3);
    System.out.println("Search for " + target3 + ": " + (result3 != -1 ? "Found at index " + result3 : "Not found"));

    int target4 = 78;
    int result4 = binarySearchRecursive(arr, target4);
    System.out.println("Search for " + target4 + ": " + (result4 != -1 ? "Found at index " + result4 : "Not found"));
  }
}

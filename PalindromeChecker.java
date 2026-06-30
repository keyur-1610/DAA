public class PalindromeChecker {

  public static boolean isPalindrome(int num) {
    
    if (num < 0) {
      return false;
    }

    int originalNum = num;
    int reversedNum = 0;

    while (num > 0) {
      int digit = num % 10;
      reversedNum = reversedNum * 10 + digit;
      num = num / 10;
    }

    return originalNum == reversedNum;
  }
  public static boolean isPalindromeString(int num) {
    
    if (num < 0) {
      return false;
    }

    String numStr = String.valueOf(num);
    String reversed = new StringBuilder(numStr).reverse().toString();

    return numStr.equals(reversed);
  }

  public static void main(String[] args) {
    
    int[] testNumbers = { 121, 1221, 12321, 123, 1, 0, -121, 100 };

    System.out.println("Palindrome Number Checker");

    for (int num : testNumbers) {
      boolean result = isPalindrome(num);
      System.out.println(num + " is a palindrome: " + result);
    }

    System.out.println("\n--- Using String Method ---\n");

    for (int num : testNumbers) {
      boolean result = isPalindromeString(num);
      System.out.println(num + " is a palindrome: " + result);
    }
  }
}

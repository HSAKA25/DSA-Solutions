/*
 * Q34: Palindrome String Check
 * Input: "abba" → true, "abc" → false, "madam" → true
 * 
 * Approach: Two pointers from both ends.
 * Time Complexity: O(n) | Space: O(1)
 */

public class Q34_PalindromeString {

    public static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("abba"));   // true
        System.out.println(isPalindrome("abc"));     // false
        System.out.println(isPalindrome("madam"));   // true
    }
}

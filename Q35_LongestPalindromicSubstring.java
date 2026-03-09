/*
 * Q35: Longest Palindromic Substring
 * Input: "babad" → Output: "bab" (or "aba")
 * 
 * Approach: Expand around center for each character (odd and even length).
 * Time Complexity: O(n²) | Space: O(1)
 */

public class Q35_LongestPalindromicSubstring {

    static int start = 0, maxLen = 0;

    public static String longestPalindrome(String s) {
        if (s.length() < 2) return s;

        start = 0;
        maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            expandAroundCenter(s, i, i);     // odd length
            expandAroundCenter(s, i, i + 1); // even length
        }

        return s.substring(start, start + maxLen);
    }

    private static void expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            if (right - left + 1 > maxLen) {
                start = left;
                maxLen = right - left + 1;
            }
            left--;
            right++;
        }
    }

    public static void main(String[] args) {
        System.out.println(longestPalindrome("babad")); // bab or aba
        System.out.println(longestPalindrome("cbbd"));  // bb
    }
}

/*
 * Q31: Check Valid Anagram
 * Input: s="anagram", t="nagaram" → Output: true
 * 
 * Approach: Count character frequencies using array of size 26.
 * Time Complexity: O(n) | Space: O(1)
 */

public class Q31_ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram"));  // true
        System.out.println(isAnagram("rat", "car"));           // false
        System.out.println(isAnagram("listen", "silent"));     // true
    }
}

/*
 * Q37: String Rotation Check
 * Input: s="abcde", goal="cdeab" → Output: true
 * 
 * Approach: If goal is a rotation of s, then goal exists in s+s.
 * Time Complexity: O(n)
 */

public class Q37_StringRotation {

    public static boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) return false;
        return (s + s).contains(goal);
    }

    public static void main(String[] args) {
        System.out.println(rotateString("abcde", "cdeab")); // true
        System.out.println(rotateString("abcde", "abced")); // false
    }
}

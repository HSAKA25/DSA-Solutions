/*
 * Q30: Reverse a String
 * Input: "GLA" → Output: "ALG"
 * 
 * Approach: Two-pointer swap on char array.
 * Time Complexity: O(n) | Space: O(n) for char array
 */

public class Q30_ReverseString {

    public static String reverse(String s) {
        char[] arr = s.toCharArray();
        int left = 0, right = arr.length - 1;

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return new String(arr);
    }

    public static void main(String[] args) {
        System.out.println(reverse("GLA"));        // ALG
        System.out.println(reverse("for"));        // rof
        System.out.println(reverse("a"));          // a
        System.out.println(reverse("Capgemini"));  // inimegpaC
    }
}

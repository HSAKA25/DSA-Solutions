/*
 * Q29: Run Length Encoding (String Compression)
 * Input: "aabbbbeeeeffggg" → Output: "a2b4e4f2g3"
 * 
 * Approach: Count consecutive characters.
 * Time Complexity: O(n)
 */

public class Q29_RunLengthEncoding {

    public static String encode(String str) {
        if (str == null || str.isEmpty()) return "";

        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                sb.append(str.charAt(i - 1));
                sb.append(count);
                count = 1;
            }
        }

        // Append last character group
        sb.append(str.charAt(str.length() - 1));
        sb.append(count);

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(encode("aabbbbeeeeffggg")); // a2b4e4f2g3
    }
}

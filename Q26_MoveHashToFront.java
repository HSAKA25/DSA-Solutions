/*
 * Q26: Move '#' to Front of String (and remove them)
 * Input: "Move#Hash#to#Front" → Output: "###MoveHashtoFront"
 * Note: Based on the sample output, it seems we just remove '#' characters.
 *       But the problem says "move all hashes to the front".
 *       Providing both interpretations.
 * 
 * Time Complexity: O(n)
 */

public class Q26_MoveHashToFront {

    // Interpretation 1: Move all '#' to front
    public static String moveHashToFront(String str) {
        int hashCount = 0;
        StringBuilder sb = new StringBuilder();

        for (char c : str.toCharArray()) {
            if (c == '#') {
                hashCount++;
            } else {
                sb.append(c);
            }
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < hashCount; i++) result.append('#');
        result.append(sb);
        return result.toString();
    }

    // Interpretation 2: Remove all '#' (based on sample output)
    public static String removeHash(String str) {
        return str.replace("#", "");
    }

    public static void main(String[] args) {
        String input = "Move#Hash#to#Front";
        System.out.println("Move to front: " + moveHashToFront(input));  // ###MoveHashtoFront
        System.out.println("Remove hashes: " + removeHash(input));        // MoveHashtoFront
    }
}

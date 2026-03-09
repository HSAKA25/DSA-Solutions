/*
 * Q33: First Non-Repeated Character in a String (return char)
 * Input: "swiss" → Output: 'w'
 * 
 * Approach: Use LinkedHashMap to maintain order + count frequency.
 * Time Complexity: O(n)
 */

import java.util.LinkedHashMap;
import java.util.Map;

public class Q33_FirstNonRepeatedChar {

    public static char firstNonRepeated(String str) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) return entry.getKey();
        }
        return '\0'; // no non-repeated character found
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeated("swiss")); // w
    }
}

/*
 * Q10: Count Occurrences of Each Element
 * Input: [1,2,3,3,4,1,4,5,1,2]
 * Output: 1 occurs 3 times, 2 occurs 2 times, etc.
 * 
 * Approach: Use LinkedHashMap to maintain insertion order and count frequencies.
 * Time Complexity: O(n) | Space: O(n)
 */

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Q10_FrequencyCount {

    public static void countFrequency(int[] arr) {
        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " occurs " + entry.getValue() + " times");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        countFrequency(arr);
        sc.close();
    }
}

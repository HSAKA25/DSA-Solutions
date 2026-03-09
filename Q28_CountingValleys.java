/*
 * Q28: Counting Valleys
 * A valley starts when going below sea level and ends when coming back to 0.
 * Input: "UDDDUDUU" → Output: 1
 * 
 * Approach: Track altitude; valley counted when returning to 0 from below.
 * Time Complexity: O(n)
 */

import java.util.Scanner;

public class Q28_CountingValleys {

    public static int countingValleys(int steps, String path) {
        int altitude = 0;
        int valleys = 0;

        for (char step : path.toCharArray()) {
            if (step == 'U') altitude++;
            else altitude--;

            // Valley ends when we come back up to sea level
            if (altitude == 0 && step == 'U') {
                valleys++;
            }
        }
        return valleys;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int steps = sc.nextInt();
        String path = sc.next();
        System.out.println(countingValleys(steps, path));
        sc.close();
    }
}

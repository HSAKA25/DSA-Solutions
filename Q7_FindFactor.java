/*
 * Q7: Find Factors
 * Problem: Find all factors of a given number.
 * Note: If negative, ignore the sign. If zero, output "No Factors".
 * Input: 54 → Output: 1,2,3,6,9,18,27,54
 * 
 * Approach: Iterate from 1 to n, check divisibility.
 * Time Complexity: O(n)
 */

import java.util.Scanner;

public class Q7_FindFactor {

    public static void findFactors(int num) {
        if (num == 0) {
            System.out.println("No Factors");
            return;
        }

        num = Math.abs(num); // ignore sign if negative

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                if (sb.length() > 0) sb.append(",");
                sb.append(i);
            }
        }
        System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        findFactors(num);
        sc.close();
    }
}

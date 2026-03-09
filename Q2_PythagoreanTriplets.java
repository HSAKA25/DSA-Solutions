/*
 * Q2: Pythagorean Triplets
 * Problem: Generate all Pythagorean triplets with values smaller than a given limit.
 * Input: limit = 20
 * Output: 3 4 5, 8 6 10, 5 12 13, 15 8 17, 12 16 20
 * 
 * Approach: Use three nested loops checking a² + b² = c²
 * Time Complexity: O(limit³)
 */

import java.util.Scanner;

public class Q2_PythagoreanTriplets {

    public static void generateTriplets(int limit) {
        for (int a = 1; a <= limit; a++) {
            for (int b = a; b <= limit; b++) {
                int cSquare = a * a + b * b;
                int c = (int) Math.sqrt(cSquare);
                if (c <= limit && c * c == cSquare) {
                    System.out.println(a + " " + b + " " + c);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter limit: ");
        int limit = sc.nextInt();
        generateTriplets(limit);
        sc.close();
    }
}

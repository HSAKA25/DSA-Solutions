/*
 * Q5: Dealership Tyres Calculator
 * Problem: Calculate total tyres in each dealership (cars have 4 tyres, bikes have 2).
 * Input: 3 dealerships with (cars, bikes) → calculate tyres
 * 
 * Approach: tyres = cars * 4 + bikes * 2
 * Time Complexity: O(n)
 */

import java.util.Scanner;

public class Q5_DealershipTyres {

    public static int calculateTyres(int cars, int bikes) {
        return (cars * 4) + (bikes * 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();  // number of dealerships

        for (int i = 0; i < n; i++) {
            int cars = sc.nextInt();
            int bikes = sc.nextInt();
            System.out.println(calculateTyres(cars, bikes));
        }
        sc.close();
    }
}

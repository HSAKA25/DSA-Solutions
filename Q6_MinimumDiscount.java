/*
 * Q6: Minimum Discount Product
 * Problem: Find the product with the minimum discount amount.
 * Input: item_name, price, discount_percentage separated by comma
 * 
 * Approach: Calculate discount for each item, track the minimum.
 * Time Complexity: O(n)
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Q6_MinimumDiscount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine().trim());

        String[] names = new String[n];
        double[] discounts = new double[n];

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            String[] parts = line.split(",");
            names[i] = parts[0].trim();
            double price = Double.parseDouble(parts[1].trim());
            double discountPercent = Double.parseDouble(parts[2].trim());
            discounts[i] = price * discountPercent / 100.0;
        }

        // Find minimum discount
        double minDiscount = Double.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (discounts[i] < minDiscount) {
                minDiscount = discounts[i];
            }
        }

        // Print all products with minimum discount (can be more than one)
        for (int i = 0; i < n; i++) {
            if (discounts[i] == minDiscount) {
                System.out.println(names[i]);
            }
        }
        sc.close();
    }
}

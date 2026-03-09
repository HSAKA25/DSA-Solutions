/*
 * Q1: Check if a Number is Prime
 * Problem: Write a function to check if a given number is prime.
 * Input: 29 → Output: True
 * 
 * Approach: Check divisibility from 2 to sqrt(n). If no divisor found, it's prime.
 * Time Complexity: O(√n)
 */

import java.util.Scanner;

public class Q1_PrimeCheck {

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println(isPrime(num));
        sc.close();
    }
}

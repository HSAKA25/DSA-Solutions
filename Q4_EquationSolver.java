/*
 * Q4: Solve the equation a³ + a²b + 2a²b + 2ab² + ab² + b³
 * Simplification: a³ + 3a²b + 3ab² + b³ = (a + b)³
 * 
 * Approach: Simplify the expression algebraically, then compute.
 * Time Complexity: O(1)
 */

import java.util.Scanner;

public class Q4_EquationSolver {

    public static long solveEquation(int a, int b) {
        // a³ + a²b + 2a²b + 2ab² + ab² + b³
        // = a³ + 3a²b + 3ab² + b³
        // = (a + b)³
        long sum = a + b;
        return sum * sum * sum;
    }

    // Alternatively, without simplification:
    public static long solveEquationExpanded(int a, int b) {
        long result = 0;
        result += (long) a * a * a;           // a³
        result += (long) a * a * b;           // a²b
        result += 2L * a * a * b;             // 2a²b
        result += 2L * a * b * b;             // 2ab²
        result += (long) a * b * b;           // ab²
        result += (long) b * b * b;           // b³
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter value of b: ");
        int b = sc.nextInt();

        System.out.println("Result (simplified): " + solveEquation(a, b));
        System.out.println("Result (expanded):   " + solveEquationExpanded(a, b));
        sc.close();
    }
}

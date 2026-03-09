/*
 * Q14: Matrix Identity Check
 * Problem: Check if two matrices are identical.
 * 
 * Approach: Compare element by element.
 * Time Complexity: O(m * n)
 */

import java.util.Arrays;

public class Q14_MatrixIdentityCheck {

    public static boolean areIdentical(int[][] a, int[][] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++) {
            if (a[i].length != b[i].length) return false;
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] != b[i][j]) return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] matA = {{1,1,1,1}, {2,2,2,2}, {3,3,3,3}, {4,4,4,4}};
        int[][] matB = {{1,1,1,1}, {2,2,2,2}, {3,3,3,3}, {4,4,4,4}};

        if (areIdentical(matA, matB))
            System.out.println("Matrices are identical");
        else
            System.out.println("Matrices are not identical");
    }
}

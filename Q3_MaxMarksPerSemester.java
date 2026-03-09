/*
 * Q3: Maximum Marks per Semester
 * Problem: Find the maximum marks scored in each semester (marks must be 0-100).
 * 
 * Approach: Use 2D array to store marks, find max in each row.
 * Time Complexity: O(n * m) where n = semesters, m = subjects
 */

import java.util.Scanner;

public class Q3_MaxMarksPerSemester {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no of semester: ");
        int semesters = sc.nextInt();

        int[] subjects = new int[semesters];
        for (int i = 0; i < semesters; i++) {
            System.out.print("Enter no of subjects in " + (i + 1) + " semester: ");
            subjects[i] = sc.nextInt();
        }

        for (int i = 0; i < semesters; i++) {
            System.out.print("Marks obtained in semester " + (i + 1) + ": ");
            int max = Integer.MIN_VALUE;
            boolean valid = true;

            for (int j = 0; j < subjects[i]; j++) {
                int mark = sc.nextInt();
                if (mark < 0 || mark > 100) {
                    System.out.println("You have entered invalid mark.");
                    valid = false;
                    break;
                }
                max = Math.max(max, mark);
            }

            if (valid) {
                System.out.println("Maximum mark in " + (i + 1) + " semester: " + max);
            }
        }
        sc.close();
    }
}

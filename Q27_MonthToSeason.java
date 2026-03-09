/*
 * Q27: Month to Season Mapper
 * March-May: Spring, June-Aug: Summer, Sep-Nov: Autumn, Dec-Feb: Winter
 * Invalid if month < 1 or > 12
 * 
 * Time Complexity: O(1)
 */

import java.util.Scanner;

public class Q27_MonthToSeason {

    public static String getSeason(int month) {
        if (month < 1 || month > 12) {
            return "Invalid Month Entered";
        }

        switch (month) {
            case 3: case 4: case 5:
                return "Spring";
            case 6: case 7: case 8:
                return "Summer";
            case 9: case 10: case 11:
                return "Autumn";
            case 12: case 1: case 2:
                return "Winter";
            default:
                return "Invalid Month Entered";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month: ");
        int month = sc.nextInt();
        System.out.println("Season: " + getSeason(month));
        sc.close();
    }
}

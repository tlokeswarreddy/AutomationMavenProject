package com.practice.dailybasis;

public class practice10 {

    public static void main(String[] args) {
        int rows = 5;

        // Upper Triangle Pattern
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                if (shouldSkipUpper(i, j)) {
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }

        System.out.println();

        // Lower Square Pattern
        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < rows; j++) {
                if (shouldSkipLower(i, j)) {
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }

        System.out.println();
    }

    // Helper method to determine skip conditions for upper triangle
    private static boolean shouldSkipUpper(int i, int j) {
        return (i == 2 && j == 2)
            || (i == 3 && (j == 2 || j == 3))
            || (i == 4 && (j == 2 || j == 3 || j == 4))
            || (i == 5 && j == 5);
    }

    // Helper method to determine skip conditions for lower square
    private static boolean shouldSkipLower(int i, int j) {
        return (i >= 2 && i <= 3 && (j == 2 || j == 3));
    }
}

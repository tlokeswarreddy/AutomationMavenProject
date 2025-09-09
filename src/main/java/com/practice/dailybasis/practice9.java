package com.practice.dailybasis;

public class practice9 {

	public static void main(String[] args) {
		int rows = 5;

		for (int i = 1; i <= rows; i++) {

			for (int j = 1; j <= i; j++) {

				if (i == 2 && j == 2 || i == 3 && (j == 2 || j == 3) || i == 4 && (j == 3 || j == 2 || j == 4)
						|| i == 5 && j == 5) {
					System.out.print("  ");
				} else {
					System.out.print("* ");
				}
			}

			System.out.println();

		}
		System.out.println();

		for (int i = 1; i <= rows - 1; i++) {

			for (int j = 1; j <= rows - 1; j++) {

				if (i >= 2 && i <= 3 && (j == 2 || j == 3 || j == 3)) {
					System.out.print("  ");
				} else {
					System.out.print("* ");
				}

			}

			System.out.println();

		}

		System.out.println();


	}

}

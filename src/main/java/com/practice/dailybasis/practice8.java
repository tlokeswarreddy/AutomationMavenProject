package com.practice.dailybasis;

public class practice8 {

	public static void main(String[] args) {
		// Write a program to print * in triangle pattern

		int rows = 5;

		for (int i = 1; i <= rows; i++) {

			for (int j = i; j < 5; j++) {

				System.out.print(" ");

			}

			for (int j = 1; j <= i; j++) {

				if(i == 3 && j == 2 || i == 4 && (j == 3 || j == 2 )|| i == 5 &&( j == 3 || j == 2 || j == 4) ) {
					System.out.print("  ");
				}
				else {
				System.out.print("* ");
				}
			}

			System.out.println();

		}
		
		for (int i = rows-1; i >=0; i--) {

			for (int j = i; j < rows; j++) {

				System.out.print(" ");

			}

			for (int j = 1; j <= i; j++) {

				if(i == 3 && j == 2 || i == 4 && (j == 3 || j == 2 )|| i == 5 &&( j == 3 || j == 2 || j == 4) ) {
					System.out.print("  ");
				}
				else {
				System.out.print("* ");
				}
			}

			System.out.println();

		}

	}

}

package com.practice.dailybasis;

public class practice6 {

	public static void main(String[] args) {
		// print prime numbers 1 to 100
		
		 
        int num = 100;

        for (int i = 2; i < num; i++) {
            boolean isPrime = true;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(i+",");
            }
        }
	}

}

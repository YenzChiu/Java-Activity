// ACTIVITY 3 - USE OF METHODS AND OPERATORS

/**
 * 
 */
package ph.com.bpi.hello;

/**
 * 
 */

import java.util.Scanner;

public class HelloMain {
	/**
	 * @param args
	 */
	public static void main(String[] args ) {
		
		// Create a Scanner object to read input
		Scanner scanner = new Scanner(System.in);
		
		// First Integer
		System.out.print("Enter first integer ");
		int num1 = scanner.nextInt();
		
		// Second Integer
		System.out.print("Enter second integer ");
		int num2 = scanner.nextInt();
		
		//Arithmetic
		int sum = num1 + num2;
		int difference = num1 - num2;
		int product = num1 * num2;

		
		//Results
		System.out.println("Sum "+ sum);
		System.out.println("Difference " + difference);
		System.out.println("Product " + product);

		
		
		scanner.close();
		
	}

}

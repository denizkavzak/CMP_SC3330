package edu.mu.exceptions.multiple;

public class Calculator {

	public static void main(String[] args) {
		
		System.out.println(divExceptionHandled("10","3") + "\n");
		System.out.println(divExceptionHandled("abc","3") + "\n");
		System.out.println(divExceptionHandled("10","abc") + "\n");
		System.out.println(divExceptionHandled("10","0") + "\n");
		
		System.out.println(divExceptionHandledFinally("10","3") + "\n");
		System.out.println(divExceptionHandledFinally("abc","3") + "\n");
		System.out.println(divExceptionHandledFinally("10","abc") + "\n");
		System.out.println(divExceptionHandledFinally("10","0") + "\n");
	}

	/**
	 * Divides 2 positive integers
	 * @param num1
	 * @param num2
	 * @return
	 */
	public static int divExceptionHandled(String num1, String num2) {
		try {
			int x = Integer.parseInt(num1);
			int y = Integer.parseInt(num2);
			int div = x/y;
			System.out.println(x + " divided by " + y + " is " + div);
			return div;
		} catch (NumberFormatException e) {
			System.out.println("Invalid number");
		} catch (ArithmeticException e) {
			System.out.println("Cannot divide by 0!");
		}
		System.out.println("Program continues here");
		return -1;
	}
	
	
	/**
	 * Divides 2 positive integers
	 * @param num1
	 * @param num2
	 * @return
	 */
	public static int divExceptionHandledFinally(String num1, String num2) {
		try {
			int x = Integer.parseInt(num1);
			int y = Integer.parseInt(num2);
			int div = x/y;
			System.out.println(x + " divided by " + y + " is " + div);
			return div;
		} catch (NumberFormatException e) {
			System.out.println("Invalid number");
		} catch (ArithmeticException e) {
			System.out.println("Cannot divide by 0!");
		} finally {
			System.out.println("This will ALWAYS run");
		}
		System.out.println("Program continues here");
		return -1;
	}
}

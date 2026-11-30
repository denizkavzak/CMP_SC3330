package edu.mu.exceptions.arithmetic;

public class Calculator {
	
	public static void main(String[] args) {
		
//		System.out.println(div(10,0));		
//		System.out.println(divInputValidated(10,0));
		System.out.println(divExceptionHandled(10,0));
	}
	
	/**
	 * Divides 2 positive integers
	 * @param x
	 * @param y
	 * @return
	 */
	public static int div(int x, int y) {
		int div = x/y;
		System.out.println(x + " divided by " + y + " is " + div);
		return div;
	}
	
	/**
	 * Divides 2 positive integers
	 * @param x
	 * @param y
	 * @return
	 */
	public static int divInputValidated(int x, int y) {
		if(y!= 0) {
			int div = x/y;
			System.out.println(x + " divided by " + y + " is " + div);
			return div;
		}
		System.out.println("Cannot divide by 0!");
		return -1;
	}
	
	/**
	 * Divides 2 positive integers
	 * @param x
	 * @param y
	 * @return
	 */
	public static int divExceptionHandled(int x, int y) {
		try {
			int div = x/y;
			System.out.println(x + " divided by " + y + " is " + div);
			return div;
		} catch (ArithmeticException e) {
			System.out.println("");
		}
		catch (Exception e) {
			System.out.println("Cannot divide by 0!");
			System.out.println(e.getMessage());
			System.err.println(e.getClass());
		} 
		System.out.println("Program continues here");
		return -1;
	}

}

package edu.mu.exceptions.mvc;

/***
 * This is an unchecked custom exception because it extends RuntimeException.
 */
public class DuplicateUserException extends RuntimeException {

	public DuplicateUserException(String message) {
		super(message);
	}
}

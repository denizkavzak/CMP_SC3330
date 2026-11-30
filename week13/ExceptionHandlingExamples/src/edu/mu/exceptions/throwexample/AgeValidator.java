package edu.mu.exceptions.throwexample;

public class AgeValidator {

    public static void validateAge(int age) {

        if (age < 0) {
        	// create and immediately throw this exception object
            throw new IllegalArgumentException("Age cannot be negative");
        }

        System.out.println("Valid age: " + age);
    }

    public static void main(String[] args) {

        validateAge(20);

        validateAge(-5);
    }
}

package edu.mu.exceptions.chain;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Student {

	public static String readFromFile() throws IOException {

        BufferedReader reader = new BufferedReader(new FileReader("student.txt"));
        String line = reader.readLine();
        reader.close();

        return line;
    }
	
	public static String loadStudentName() throws IOException {
	    return readFromFile();
	}
	
	public static void printStudent() throws IOException {
	    String name = loadStudentName();
	    System.out.println(name);
	}
	
	public static void main(String[] args) {
	    try {
	        printStudent();

	    } catch (IOException e) {
	        System.out.println("Could not load student");
	    }
	}
	
}

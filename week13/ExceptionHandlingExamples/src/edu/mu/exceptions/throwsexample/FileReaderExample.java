package edu.mu.exceptions.throwsexample;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderExample {

	// This method might throw an IOException. It is passing responsibility to its caller.
    public static String readFirstLine(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line =reader.readLine();
        reader.close();

        return line;
    }

    public static void main(String[] args) {
        try {
            String line = readFirstLine("data.txt");
            System.out.println(line);
            
        } catch (IOException e) { // the caller handles it
            System.out.println("Could not read the file");
        }
    }
}

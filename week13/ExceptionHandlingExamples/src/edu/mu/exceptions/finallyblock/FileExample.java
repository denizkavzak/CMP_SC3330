package edu.mu.exceptions.finallyblock;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileExample {

    public static void main(String[] args) {

        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader("data.txt"));
            String line = reader.readLine(); // even if this line fails, finally will still run
            System.out.println(line);

        } catch (IOException e) {
            System.out.println("Could not read the file");
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("File closed");

                } catch (IOException e) {

                    System.out.println("Could not close the file");
                }
            }
        }
    }
}
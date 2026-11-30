package edu.mu.exceptions.finallyblock;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileExample2 {

    public static void main(String[] args) throws FileNotFoundException {

        BufferedReader reader = new BufferedReader(new FileReader("data.txt"));
        
        //throw new FileNotFoundException("message");

    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.filemanipulation1;

/**
 *
 * @author hp
 */
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class FileManipulation1 {

    public static void main(String[] args)  throws IOException {
        /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author hp
 */

    // Step 1: Text to write
    String text = "Hello! Welcome to Java File Manipulation.";

    // Step 2: Write text into a file
    OutputStream fout = new FileOutputStream("mytext.txt");

    fout.write(text.getBytes());

    fout.close();

    System.out.println("Text written successfully!");

    // Step 3: Read text from the same file
    InputStream fin = new FileInputStream("mytext.txt");

    int c;

    // Step 4: Read until the end of the file
    while ((c = fin.read()) != -1) {
        System.out.print((char)c);
    }

    // Step 5: Close the input stream
    fin.close();
 }
}

/**
 *  Java program to demonstrate split function.
 */

package com.mysplit;

import java.util.Arrays;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating a String variable.
        String str = new String("I am a String variable");

        // Creating an array of words using space as a delimiter.
        String[] arr = str.split(" ");

        // Printing an arr to console.
        System.out.println(Arrays.toString(arr)); // Output: [I, am, a, String, variable]
    }
}
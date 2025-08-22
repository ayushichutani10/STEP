package step_sem3.strings.practiceproblems;

import java.util.*;

public class StringProcessing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.println("Enter a string:");
        String input = sc.nextLine();

        
     

       
        System.out.println("Length of string: " + input.length());

       
        System.out.println("Uppercase: " + input.toUpperCase());
        System.out.println("Lowercase: " + input.toLowerCase());

        
        if (input.length() > 0) {
            System.out.println("First character: " + input.charAt(0));
            System.out.println("Last character: " + input.charAt(input.length() - 1));
        }

        
        if (input.length() >= 3) {
            System.out.println("Substring (first 3 chars): " + input.substring(0, 3));
        }

        // IndexOf example
        System.out.println("Index of 'a' (if present): " + input.indexOf("a"));

        // Trim (remove spaces from start & end)
        System.out.println("Trimmed string: '" + input.trim() + "'");

       
    }
}

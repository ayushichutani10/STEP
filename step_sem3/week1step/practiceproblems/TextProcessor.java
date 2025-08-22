package step_sem3.strings.practiceproblems;

import java.util.*;

public class TextProcessor {

    
    public static void showMenu() {
        System.out.println("\n--- Simple Text Processor ---");
        System.out.println("1. Show length of text");
        System.out.println("2. Convert to UPPERCASE");
        System.out.println("3. Convert to lowercase");
        System.out.println("4. Find substring");
        System.out.println("5. Replace substring");
        System.out.println("6. Split into words");
        System.out.println("7. Compare with another string");
        System.out.println("8. Trim spaces");
        System.out.println("9. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.println("Enter your text:");
        String text = sc.nextLine();

        while (true) {
            showMenu();
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1: // length
                    System.out.println("Length of text: " + text.length());
                    break;

                case 2: // uppercase
                    System.out.println("UPPERCASE: " + text.toUpperCase());
                    break;

                case 3: // lowercase
                    System.out.println("lowercase: " + text.toLowerCase());
                    break;

                case 4: // find substring
                    System.out.print("Enter substring to find: ");
                    String sub = sc.nextLine();
                    int index = text.indexOf(sub);
                    if (index != -1)
                        System.out.println("Substring found at position: " + index);
                    else
                        System.out.println("Substring not found.");
                    break;

                case 5: // replace substring
                    System.out.print("Enter substring to replace: ");
                    String oldSub = sc.nextLine();
                    System.out.print("Enter replacement: ");
                    String newSub = sc.nextLine();
                    String replaced = text.replace(oldSub, newSub);
                    System.out.println("Result: " + replaced);
                    break;

                case 6: // split into words
                    String[] words = text.trim().split("\\s+");
                    System.out.println("Words in text:");
                    for (String w : words) {
                        System.out.println(w);
                    }
                    break;

                case 7: // compare
                    System.out.print("Enter another string to compare: ");
                    String other = sc.nextLine();
                    if (text.equals(other))
                        System.out.println("Strings are exactly equal.");
                    else if (text.equalsIgnoreCase(other))
                        System.out.println("Strings are equal ignoring case.");
                    else
                        System.out.println("Strings are different.");
                    break;

                case 8: // trim
                    System.out.println("Trimmed text: '" + text.trim() + "'");
                    break;

                case 9: // exit
                    System.out.println("Exiting Text Processor...");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

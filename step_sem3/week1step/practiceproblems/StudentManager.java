package step_sem3.strings.practiceproblems;

import java.util.*;

public class StudentManager {
    
    
    public static void displayStudents(String[] students, int count) {
        if (count == 0) {
            System.out.println("No students in the list.");
            return;
        }
        System.out.println("\nList of Students:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + students[i]);
        }
    }

    public static void searchStudent(String[] students, int count, String name) {
        for (int i = 0; i < count; i++) {
            if (students[i].equalsIgnoreCase(name)) {
                System.out.println(name + " found at position " + (i + 1));
                return;
            }
        }
        System.out.println(name + " not found in the list.");
    }

    
    public static void sortStudents(String[] students, int count) {
        Arrays.sort(students, 0, count);
        System.out.println("Students sorted alphabetically!");
    }

  
    public static int deleteStudent(String[] students, int count, String name) {
        for (int i = 0; i < count; i++) {
            if (students[i].equalsIgnoreCase(name)) {
                
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                students[count - 1] = null;
                System.out.println(name + " has been removed.");
                return count - 1; 
            }
        }
        System.out.println(name + " not found, cannot delete.");
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] students = new String[50]; // Max 50 students
        int count = 0; // Current number of students

        while (true) {
            System.out.println("\n--- Student Manager ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Sort Students");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    if (count < students.length) {
                        students[count++] = name;
                        System.out.println(name + " added successfully!");
                    } else {
                        System.out.println("List is full, cannot add more students.");
                    }
                    break;

                case 2:
                    displayStudents(students, count);
                    break;

                case 3:
                    System.out.print("Enter student name to search: ");
                    String searchName = sc.nextLine();
                    searchStudent(students, count, searchName);
                    break;

                case 4:
                    sortStudents(students, count);
                    break;

                case 5:
                    System.out.print("Enter student name to delete: ");
                    String deleteName = sc.nextLine();
                    count = deleteStudent(students, count, deleteName);
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}

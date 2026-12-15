// 14 DEC
// College Student Registration System (Java 9 + Java 11 APIs)

import java.util.*;

public class D11 {
    public static void main(String[] args) {

// 1. Course list using List.of() (Java 9)
        List<String> courses = List.of("Java", "Python", "SQL", "Web Development");

// 2. Student ID and name using Map.of() (Java 9)
        Map<Integer, String> students = Map.of(
            101, "  Ravi  ",
            102, "Kiran",
            103, "   "
        );

// 7. Welcome message using repeat() (Java 11)
        System.out.println("=".repeat(40));
        System.out.println("  Welcome to College Registration");
        System.out.println("=".repeat(40));

// 3. Display all courses
        System.out.println("Available Courses:");
        for (String c : courses) {
            System.out.println("- " + c);
        }

// 4. Get a student using ID
        int id = 101;
        String name = students.get(id);
        System.out.println("\nStudent with ID " + id + ": [" + name + "]");

// 6. Remove extra spaces using strip() (Java 11)
        System.out.println("After strip(): [" + name.strip() + "]");

// 5. Check blank names using isBlank() (Java 11)
        for (int sid : students.keySet()) {
            String sname = students.get(sid);
            if (sname.isBlank()) {
                System.out.println("ID " + sid + " -> name is blank");
            } else {
                System.out.println("ID " + sid + " -> " + sname.strip());
            }
        }

// 8. Display multiple course names using lines() (Java 11)
        String courseText = "Java\nPython\nSQL\nWeb Development";
        System.out.println("\nCourses using lines():");
        courseText.lines().forEach(System.out::println);

// Bonus 1: try adding a course to the immutable list
        try {
            courses.add("C++");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nCannot add course: " + e);
        }

// Bonus 2: try updating a student in the immutable map
        try {
            students.put(102, "Kiran Kumar");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot update student: " + e);
        }

// Why the exception?
// List.of() and Map.of() create IMMUTABLE collections.
// Once created, we cannot add, remove or change anything.
// So add() / put() throw UnsupportedOperationException.
// If we need changes, copy it into a normal list: new ArrayList<>(courses)
    }
}

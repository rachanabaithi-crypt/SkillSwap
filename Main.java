import java.util.ArrayList;
import java.util.Scanner;

class Student {

    String name;
    String knows;
    String wants;

    // Constructor
    Student(String name, String knows, String wants) {
        this.name = name;
        this.knows = knows;
        this.wants = wants;
    }

    // Display student details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Knows: " + knows);
        System.out.println("Wants to Learn: " + wants);
        System.out.println("-------------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Stores multiple students
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== SKILLSWAP =====");
            System.out.println("1. Register Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Find Skill Match");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            // 1. Register Student
            if (choice == 1) {

                System.out.print("Enter student name: ");
                String name = sc.nextLine();

                System.out.print("Enter skill you know: ");
                String knows = sc.nextLine();

                System.out.print("Enter skill you want to learn: ");
                String wants = sc.nextLine();

                Student s = new Student(name, knows, wants);

                students.add(s);

                System.out.println("\nStudent registered successfully!");

            }

            // 2. View All Students
            else if (choice == 2) {

                if (students.size() == 0) {
                    System.out.println("\nNo students registered.");
                }
                else {

                    System.out.println("\n===== STUDENT DETAILS =====");

                    for (Student s : students) {
                        s.display();
                    }
                }
            }

            // 3. Search Student
            else if (choice == 3) {

                System.out.print("Enter student name: ");
                String searchName = sc.nextLine();

                boolean found = false;

                for (Student s : students) {

                    if (s.name.equalsIgnoreCase(searchName)) {

                        System.out.println("\nStudent Found!");
                        s.display();

                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student not found.");
                }
            }

            // 4. Find Skill Match
            else if (choice == 4) {

                System.out.print("Enter your name: ");
                String currentName = sc.nextLine();

                Student currentStudent = null;

                // Find current student
                for (Student s : students) {

                    if (s.name.equalsIgnoreCase(currentName)) {
                        currentStudent = s;
                        break;
                    }
                }

                if (currentStudent == null) {

                    System.out.println("Student not found.");

                }
                else {

                    boolean matchFound = false;

                    // Check for matching student
                    for (Student s : students) {

                        if (!s.name.equalsIgnoreCase(currentStudent.name)) {

                            /*
                             Student 1 wants what Student 2 knows
                             AND
                             Student 2 wants what Student 1 knows
                            */

                            if (s.knows.equalsIgnoreCase(currentStudent.wants)
                                    && s.wants.equalsIgnoreCase(currentStudent.knows)) {

                                System.out.println("\n===== SKILL MATCH FOUND =====");

                                System.out.println(
                                        currentStudent.name + " knows "
                                        + currentStudent.knows
                                        + " and wants to learn "
                                        + currentStudent.wants
                                );

                                System.out.println(
                                        s.name + " knows "
                                        + s.knows
                                        + " and wants to learn "
                                        + s.wants
                                );

                                System.out.println("\nYou can learn from each other!");

                                matchFound = true;
                            }
                        }
                    }

                    if (!matchFound) {
                        System.out.println("\nNo matching student found.");
                    }
                }
            }

            // 5. Exit
            else if (choice == 5) {

                System.out.println("\nThank you for using SkillSwap!");
                break;
            }

            else {
                System.out.println("\nInvalid choice!");
            }
        }

        sc.close();
    }
}
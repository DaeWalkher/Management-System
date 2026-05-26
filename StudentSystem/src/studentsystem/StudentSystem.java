package studentsystem;  

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    int age;
    double grade;
    String course;
}

public class StudentSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        ArrayList<Student> list = new ArrayList<>();
        
        int nextId = 1;
        int choice;

        while (true) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search by Name");
            System.out.println("4. Update Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Show Average Grade");
            System.out.println("7. Exit");
            System.out.print("Enter choice (1-7): ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    Student s = new Student();
                    s.id = nextId++;
                    System.out.print("Enter name: ");
                    s.name = input.nextLine();
                    System.out.print("Enter age: ");
                    s.age = input.nextInt();
                    do {
                        System.out.print("Enter grade (0-100): ");
                        s.grade = input.nextDouble();
                        if (s.grade < 0 || s.grade > 100) {
                            System.out.println("Error: Grade must be between 0 and 100.");
                        }
                    } while (s.grade < 0 || s.grade > 100);
                    input.nextLine();
                    System.out.print("Enter course: ");
                    s.course = input.nextLine();
                    list.add(s);
                    System.out.println("Student added! ID = " + s.id);
                    break;

                case 2:
                    if (list.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\nID | Name | Age | Grade | Course");
                        System.out.println("--------------------------------");
                        for (int i = 0; i < list.size(); i++) {
                            Student st = list.get(i);
                            System.out.println(st.id + " | " + st.name + " | " + st.age + " | " + st.grade + " | " + st.course);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String search = input.nextLine().toLowerCase();
                    boolean found = false;
                    for (int i = 0; i < list.size(); i++) {
                        Student st = list.get(i);
                        if (st.name.toLowerCase().contains(search)) {
                            System.out.println(st.id + " | " + st.name + " | " + st.age + " | " + st.grade + " | " + st.course);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No student found with that name.");
                    }
                    break;

                case 4:
                    System.out.print("Enter student ID to update: ");
                    int upId = input.nextInt();
                    input.nextLine();
                    boolean upFound = false;
                    for (int i = 0; i < list.size(); i++) {
                        Student st = list.get(i);
                        if (st.id == upId) {
                            System.out.print("Enter new name: ");
                            st.name = input.nextLine();
                            System.out.print("Enter new age: ");
                            st.age = input.nextInt();
                            do {
                                System.out.print("Enter new grade (0-100): ");
                                st.grade = input.nextDouble();
                                if (st.grade < 0 || st.grade > 100) {
                                    System.out.println("Error: Grade must be between 0 and 100.");
                                }
                            } while (st.grade < 0 || st.grade > 100);
                            input.nextLine();
                            System.out.print("Enter new course: ");
                            st.course = input.nextLine();
                            System.out.println("Student updated!");
                            upFound = true;
                            break;
                        }
                    }
                    if (!upFound) {
                        System.out.println("Error: Student ID " + upId + " not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter student ID to remove: ");
                    int remId = input.nextInt();
                    input.nextLine();
                    boolean remFound = false;
                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).id == remId) {
                            list.remove(i);
                            System.out.println("Student removed!");
                            remFound = true;
                            break;
                        }
                    }
                    if (!remFound) {
                        System.out.println("Error: Student ID " + remId + " not found.");
                    }
                    break;

                case 6:
                    if (list.isEmpty()) {
                        System.out.println("No students to calculate.");
                    } else {
                        double total = 0;
                        for (int i = 0; i < list.size(); i++) {
                            total = total + list.get(i).grade;
                        }
                        System.out.println("Average grade: " + (total / list.size()));
                    }
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice! Please enter 1 to 7 only.");
            }
        }
    }
}
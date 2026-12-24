
import java.util.*;
import java.io.*;

class Student {
    int id;
    String name;
    String department;

    Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public String toString() {
        return "ID: " + id +
               " | Name: " + name +
               " | Department: " + department;
    }
}

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static HashMap<Integer, Student> studentMap = new HashMap<>();
    static HashSet<Integer> studentIds = new HashSet<>();

    static Scanner sc = new Scanner(System.in);

    // Add Student
    static void addStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (studentIds.contains(id)) {
                System.out.println("ID already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            Student s = new Student(id, name, dept);

            students.add(s);
            studentMap.put(id, s);
            studentIds.add(id);

            System.out.println("Student added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Enter a number.");
        }
    }

    // View Students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\nStudent Records:");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Search Student
    static void searchStudent() {
        try {
            System.out.print("Enter ID to search: ");
            int id = Integer.parseInt(sc.nextLine());

            Student s = studentMap.get(id);

            if (s != null) {
                System.out.println(s);
            } else {
                System.out.println("Student not found.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
        }
    }

    // Update Student
    static void updateStudent() {
        try {
            System.out.print("Enter ID to update: ");
            int id = Integer.parseInt(sc.nextLine());

            Student s = studentMap.get(id);

            if (s == null) {
                System.out.println("Student not found.");
                return;
            }

            System.out.print("Enter new name: ");
            s.name = sc.nextLine();

            System.out.print("Enter new department: ");
            s.department = sc.nextLine();

            System.out.println("Student updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
        }
    }

    // Delete Student
    static void deleteStudent() {
        try {
            System.out.print("Enter ID to delete: ");
            int id = Integer.parseInt(sc.nextLine());

            Student s = studentMap.get(id);

            if (s != null) {
                students.remove(s);
                studentMap.remove(id);
                studentIds.remove(id);

                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
        }
    }

    // Save Students to File
    static void saveStudents() {
        try (PrintWriter writer =
             new PrintWriter(new FileWriter("students.txt"))) {

            for (Student s : students) {
                writer.println(s.id + "," +
                    s.name + "," + s.department);
            }

            System.out.println("Records saved successfully!");

        } catch (IOException e) {
            System.out.println("File saving error!");
        }
    }

    // Load Students from File
    static void loadStudents() {
        try (BufferedReader reader =
             new BufferedReader(new FileReader("students.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", 3);

                if (data.length == 3) {
                    int id = Integer.parseInt(data[0]);

                    if (!studentIds.contains(id)) {
                        Student s = new Student(
                            id, data[1], data[2]
                        );

                        students.add(s);
                        studentMap.put(id, s);
                        studentIds.add(id);
                    }
                }
            }

            System.out.println("Records loaded successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("No saved file found yet.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading student records.");
        }
    }

    // Main Method
    public static void main(String[] args) {

        loadStudents();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save Students");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    addStudent();
                    break;

                case "2":
                    viewStudents();
                    break;

                case "3":
                    searchStudent();
                    break;

                case "4":
                    updateStudent();
                    break;

                case "5":
                    deleteStudent();
                    break;

                case "6":
                    saveStudents();
                    break;

                case "7":
                    saveStudents();
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

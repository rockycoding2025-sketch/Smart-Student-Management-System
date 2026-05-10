import dao.StudentDAO;
import model.Student;
import service.StudentService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final StudentService studentService = new StudentService();

    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("  WELCOME TO SMART STUDENT MANAGEMENT SYSTEM ");
        System.out.println("=============================================");

        if (!adminLogin()) {
            System.out.println("Maximum login attempts exceeded. Exiting...");
            return;
        }

        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    sortStudentsByMarks();
                    break;
                case 7:
                    filterStudentsByDepartment();
                    break;
                case 8:
                    viewTopStudents();
                    break;
                case 9:
                    exit = true;
                    System.out.println("Exiting System. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number between 1 and 9.");
            }
        }
        scanner.close();
    }

    private static boolean adminLogin() {
        final String ADMIN_USER = "admin";
        final String ADMIN_PASS = "admin123";
        int attempts = 3;

        while (attempts > 0) {
            System.out.println("\n--- ADMIN LOGIN ---");
            System.out.print("Username: ");
            String username = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (ADMIN_USER.equals(username) && ADMIN_PASS.equals(password)) {
                System.out.println("Login successful!");
                return true;
            } else {
                attempts--;
                System.out.println("Invalid credentials. Attempts remaining: " + attempts);
            }
        }
        return false;
    }

    private static void printMenu() {
        System.out.println("\n===== SMART STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Sort by Marks");
        System.out.println("7. Filter by Department");
        System.out.println("8. View Top Students");
        System.out.println("9. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getUserChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            return choice;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // clear invalid input
            return -1;
        }
    }

    private static void addStudent() {
        System.out.println("\n--- ADD NEW STUDENT ---");
        try {
            System.out.print("Enter Student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // consume newline

            // Check if ID already exists
            if (studentDAO.getStudentById(id) != null) {
                System.out.println("Error: Student with ID " + id + " already exists.");
                return;
            }

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Department: ");
            String department = scanner.nextLine();

            System.out.print("Enter Course: ");
            String course = scanner.nextLine();

            System.out.print("Enter Semester: ");
            int semester = scanner.nextInt();

            System.out.print("Enter Marks (0-100): ");
            double marks = scanner.nextDouble();

            System.out.print("Enter Attendance Percentage (0-100): ");
            double attendance = scanner.nextDouble();
            scanner.nextLine(); // consume newline

            Student student = new Student(id, name, department, course, semester, marks, attendance);

            if (studentService.validateStudentData(student)) {
                studentService.applyBusinessLogic(student);
                if (studentDAO.addStudent(student)) {
                    System.out.println("Student added successfully!");
                } else {
                    System.out.println("Failed to add student. Please check database connection.");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input format.");
            scanner.nextLine(); // clear invalid input
        }
    }

    private static void viewStudents() {
        System.out.println("\n--- ALL STUDENTS ---");
        studentDAO.viewAllStudents();
    }

    private static void searchStudent() {
        System.out.print("\nEnter Student ID or Name to search: ");
        String searchTerm = scanner.nextLine();
        studentDAO.searchStudent(searchTerm);
    }

    private static void updateStudent() {
        System.out.println("\n--- UPDATE STUDENT ---");
        try {
            System.out.print("Enter Student ID to update: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // consume newline

            Student existingStudent = studentDAO.getStudentById(id);
            if (existingStudent == null) {
                System.out.println("Error: Student not found with ID: " + id);
                return;
            }

            System.out.println("Current details: " + existingStudent.getName() + " | Dept: " + existingStudent.getDepartment() + " | Sem: " + existingStudent.getSemester());
            
            System.out.print("Enter New Department (or press Enter to keep '" + existingStudent.getDepartment() + "'): ");
            String newDept = scanner.nextLine();
            if (newDept.trim().isEmpty()) newDept = existingStudent.getDepartment();

            System.out.print("Enter New Semester (or 0 to keep '" + existingStudent.getSemester() + "'): ");
            int newSem = scanner.nextInt();
            if (newSem == 0) newSem = existingStudent.getSemester();

            System.out.print("Enter New Marks (or -1 to keep '" + existingStudent.getMarks() + "'): ");
            double newMarks = scanner.nextDouble();
            if (newMarks == -1) newMarks = existingStudent.getMarks();

            System.out.print("Enter New Attendance (or -1 to keep '" + existingStudent.getAttendance() + "'): ");
            double newAttendance = scanner.nextDouble();
            if (newAttendance == -1) newAttendance = existingStudent.getAttendance();
            scanner.nextLine(); // consume newline

            // Validate using a temporary object
            Student tempStudent = new Student(id, existingStudent.getName(), newDept, existingStudent.getCourse(), newSem, newMarks, newAttendance);
            
            if (studentService.validateStudentData(tempStudent)) {
                studentService.applyBusinessLogic(tempStudent);
                if (studentDAO.updateStudent(id, tempStudent.getMarks(), tempStudent.getGrade(), tempStudent.getAttendance(), tempStudent.getAttendanceStatus(), tempStudent.getDepartment(), tempStudent.getSemester())) {
                    System.out.println("Student updated successfully!");
                } else {
                    System.out.println("Failed to update student.");
                }
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input format.");
            scanner.nextLine(); // clear input
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT ---");
        try {
            System.out.print("Enter Student ID to delete: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (studentDAO.getStudentById(id) == null) {
                System.out.println("Error: Student not found with ID: " + id);
                return;
            }

            System.out.print("Are you sure you want to delete this student? (y/n): ");
            String confirm = scanner.nextLine();
            
            if (confirm.equalsIgnoreCase("y")) {
                if (studentDAO.deleteStudent(id)) {
                    System.out.println("Student deleted successfully!");
                } else {
                    System.out.println("Failed to delete student.");
                }
            } else {
                System.out.println("Deletion cancelled.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input format.");
            scanner.nextLine(); // clear input
        }
    }

    private static void sortStudentsByMarks() {
        System.out.println("\n--- STUDENTS SORTED BY MARKS ---");
        studentDAO.sortStudentsByMarks();
    }

    private static void filterStudentsByDepartment() {
        System.out.print("\nEnter Department to filter by: ");
        String department = scanner.nextLine();
        System.out.println("\n--- STUDENTS IN " + department.toUpperCase() + " ---");
        studentDAO.filterStudentsByDepartment(department);
    }

    private static void viewTopStudents() {
        System.out.print("\nEnter number of top students to view: ");
        try {
            int limit = scanner.nextInt();
            scanner.nextLine(); // consume newline
            if (limit <= 0) {
                System.out.println("Invalid number.");
                return;
            }
            System.out.println("\n--- TOP " + limit + " STUDENTS ---");
            studentDAO.viewTopStudents(limit);
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input format.");
            scanner.nextLine(); // clear input
        }
    }
}

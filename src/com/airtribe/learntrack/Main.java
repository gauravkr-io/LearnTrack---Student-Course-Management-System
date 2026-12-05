package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static StudentService studentService = new StudentService(new StudentRepository());
    private static CourseService courseService = new CourseService(new CourseRepository());
    private static EnrollmentService enrollmentService =
            new EnrollmentService(new EnrollmentRepository(), studentService, courseService);

    public static void main(String[] args) {
        System.out.println("Welcome to " + AppConstants.APP_NAME);

        boolean running = true;
        while (running) {
            showMainMenu();
            try {
                int choice = readInt("Enter your choice: ");
                switch (choice) {
                    case MenuOptions.STUDENT_MENU:
                        handleStudentMenu();
                        break;
                    case MenuOptions.COURSE_MENU:
                        handleCourseMenu();
                        break;
                    case MenuOptions.ENROLLMENT_MENU:
                        handleEnrollmentMenu();
                        break;
                    case MenuOptions.EXIT:
                        running = false;
                        break;
                    default:
                        System.out.println("Option not found, please choose from the menu.");
                }
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Goodbye!");
        scanner.close();
    }

    // ---------- menus ----------

    private static void showMainMenu() {
        System.out.println();
        System.out.println("===== " + AppConstants.APP_NAME + " Main Menu =====");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("0. Exit");
    }

    private static void showStudentMenu() {
        System.out.println();
        System.out.println("--- Student Management ---");
        System.out.println("1. Add new student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Deactivate a student");
        System.out.println("0. Back");
    }

    private static void showCourseMenu() {
        System.out.println();
        System.out.println("--- Course Management ---");
        System.out.println("1. Add new course");
        System.out.println("2. View all courses");
        System.out.println("3. Activate a course");
        System.out.println("4. Deactivate a course");
        System.out.println("0. Back");
    }

    private static void showEnrollmentMenu() {
        System.out.println();
        System.out.println("--- Enrollment Management ---");
        System.out.println("1. Enroll a student in a course");
        System.out.println("2. View enrollments for a student");
        System.out.println("3. Mark enrollment as completed");
        System.out.println("4. Mark enrollment as cancelled");
        System.out.println("0. Back");
    }

    // ---------- student ----------

    private static void handleStudentMenu() {
        int choice = -1;
        do {
            showStudentMenu();
            try {
                choice = readInt("Enter your choice: ");
                switch (choice) {
                    case MenuOptions.ADD_STUDENT:
                        addStudent();
                        break;
                    case MenuOptions.VIEW_STUDENTS:
                        viewAllStudents();
                        break;
                    case MenuOptions.SEARCH_STUDENT:
                        searchStudent();
                        break;
                    case MenuOptions.DEACTIVATE_STUDENT:
                        deactivateStudent();
                        break;
                    case MenuOptions.BACK:
                        break;
                    default:
                        System.out.println("Option not found, please choose from the menu.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != MenuOptions.BACK);
    }

    private static void addStudent() {
        String firstName = readLine("First name: ");
        String lastName = readLine("Last name: ");
        String email = readLine("Email (press Enter to skip): ");
        String batch = readLine("Batch: ");

        Student student;
        if (email.trim().isEmpty()) {
            student = studentService.addStudent(firstName, lastName, batch);
        } else {
            student = studentService.addStudent(firstName, lastName, email, batch);
        }
        System.out.println("Student added: " + student);
    }

    private static void viewAllStudents() {
        ArrayList<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent() {
        int id = readInt("Enter student ID: ");
        System.out.println(studentService.findStudentById(id));
    }

    private static void deactivateStudent() {
        int id = readInt("Enter student ID to deactivate: ");
        Student student = studentService.deactivateStudent(id);
        System.out.println("Student deactivated: " + student);
    }

    // ---------- course ----------

    private static void handleCourseMenu() {
        int choice = -1;
        do {
            showCourseMenu();
            try {
                choice = readInt("Enter your choice: ");
                switch (choice) {
                    case MenuOptions.ADD_COURSE:
                        addCourse();
                        break;
                    case MenuOptions.VIEW_COURSES:
                        viewAllCourses();
                        break;
                    case MenuOptions.ACTIVATE_COURSE:
                        activateCourse();
                        break;
                    case MenuOptions.DEACTIVATE_COURSE:
                        deactivateCourse();
                        break;
                    case MenuOptions.BACK:
                        break;
                    default:
                        System.out.println("Option not found, please choose from the menu.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != MenuOptions.BACK);
    }

    private static void addCourse() {
        String courseName = readLine("Course name: ");
        String description = readLine("Description: ");
        int weeks = readInt("Duration in weeks: ");

        Course course = courseService.addCourse(courseName, description, weeks);
        System.out.println("Course added: " + course);
    }

    private static void viewAllCourses() {
        ArrayList<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses added yet.");
            return;
        }
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    private static void activateCourse() {
        int id = readInt("Enter course ID to activate: ");
        Course course = courseService.activateCourse(id);
        System.out.println("Course activated: " + course);
    }

    private static void deactivateCourse() {
        int id = readInt("Enter course ID to deactivate: ");
        Course course = courseService.deactivateCourse(id);
        System.out.println("Course deactivated: " + course);
    }

    // ---------- enrollment ----------

    private static void handleEnrollmentMenu() {
        int choice = -1;
        do {
            showEnrollmentMenu();
            try {
                choice = readInt("Enter your choice: ");
                switch (choice) {
                    case MenuOptions.ENROLL_STUDENT:
                        enrollStudent();
                        break;
                    case MenuOptions.VIEW_ENROLLMENTS:
                        viewEnrollmentsForStudent();
                        break;
                    case MenuOptions.COMPLETE_ENROLLMENT:
                        completeEnrollment();
                        break;
                    case MenuOptions.CANCEL_ENROLLMENT:
                        cancelEnrollment();
                        break;
                    case MenuOptions.BACK:
                        break;
                    default:
                        System.out.println("Option not found, please choose from the menu.");
                }
            } catch (InvalidInputException | EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != MenuOptions.BACK);
    }

    private static void enrollStudent() {
        int studentId = readInt("Enter student ID: ");
        int courseId = readInt("Enter course ID: ");
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Enrolled successfully: " + enrollment);
    }

    private static void viewEnrollmentsForStudent() {
        int studentId = readInt("Enter student ID: ");
        ArrayList<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("This student has no enrollments yet.");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }

    private static void completeEnrollment() {
        int enrollmentId = readInt("Enter enrollment ID: ");
        Enrollment enrollment = enrollmentService.markCompleted(enrollmentId);
        System.out.println("Marked as completed: " + enrollment);
    }

    private static void cancelEnrollment() {
        int enrollmentId = readInt("Enter enrollment ID: ");
        Enrollment enrollment = enrollmentService.markCancelled(enrollmentId);
        System.out.println("Marked as cancelled: " + enrollment);
    }

    // ---------- input helpers ----------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            // input stream ended (Ctrl+D or piped input), nothing more to read
            System.out.println();
            System.out.println("No more input, closing the app.");
            System.exit(0);
        }
        return scanner.nextLine();
    }

    private static int readInt(String prompt) {
        return InputValidator.parseInt(readLine(prompt));
    }
}

package com.airtribe.learntrack.ui;


import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.entity.Course;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static StudentService studentService = new StudentService();
    static CourseService courseService = new CourseService();

    static EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT COURSE MANAGEMENT =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");

            choice = readInt("Enter choice: ");

            try {
                switch (choice) {

                    case 1:
                        studentMenu();
                        break;

                    case 2:
                        courseMenu();
                        break;

                    case 3:
                        enrollmentMenu();
                        break;

                    case 0:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid menu option!");
                }

            } catch (EntityNotFoundException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            }

        } while (choice != 0);

        sc.close();
    }

    // Student Menu
    static void studentMenu() throws EntityNotFoundException {

        int choice;

        do {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Update Student");
            System.out.println("0. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    System.out.print("First Name: ");
                    String first = sc.nextLine();

                    System.out.print("Last Name: ");
                    String last = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Batch: ");
                    String batch = sc.nextLine();

                    studentService.addStudent(
                            first, last, email, batch
                    );
                    break;

                case 2:
                    for (com.airtribe.learntrack.entity.Student s : studentService.listStudents()) {
                        System.out.println(
                                s.getId() + " | "
                                        + s.getDisplayName() + " | "
                                        + s.getEmail() + " | "
                                        + s.getBatch() + " | "
                                        + (s.isActive() ? "Active" : "Inactive")
                        );
                    }
                    break;

                case 3:
                    int sid = readInt("Enter Student ID: ");
                    com.airtribe.learntrack.entity.Student s = studentService.findStudent(sid);

                    System.out.println("Name: " + s.getDisplayName());
                    System.out.println("Email: " + s.getEmail());
                    System.out.println("Batch: " + s.getBatch());
                    break;

                case 4:
                    int deactivateId =
                            readInt("Enter Student ID: ");

                    studentService.removeStudent(deactivateId);
                    break;

                case 5:
                    int updateId = readInt("Enter Student ID: ");

                    System.out.print("New Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("New Batch: ");
                    String newBatch = sc.nextLine();

                    studentService.updateStudent(
                            updateId, newEmail, newBatch
                    );
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // Course Menu
    static void courseMenu() throws EntityNotFoundException {

        int choice;

        do {
            System.out.println("\n--- COURSE MANAGEMENT ---");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Activate Course");
            System.out.println("4. Deactivate Course");
            System.out.println("0. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    System.out.print("Course Name: ");
                    String name = sc.nextLine();

                    System.out.print("Description: ");
                    String description = sc.nextLine();

                    int duration =
                            readInt("Duration in weeks: ");

                    if (duration <= 0) {
                        throw new IllegalArgumentException(
                                "Duration must be positive."
                        );
                    }

                    courseService.addCourse(
                            name, description, duration
                    );
                    break;

                case 2:
                    for (Course c : courseService.listCourses()) {
                        System.out.println(
                                c.getId() + " | "
                                        + c.getCourseName() + " | "
                                        + c.getDescription() + " | "
                                        + c.getDurationInWeeks() + " weeks | "
                                        + (c.isActive() ? "Active" : "Inactive")
                        );
                    }
                    break;

                case 3:
                    int activateId =
                            readInt("Enter Course ID: ");

                    courseService.updateCourse(
                            activateId, true
                    );
                    break;

                case 4:
                    int deactivateId =
                            readInt("Enter Course ID: ");

                    courseService.updateCourse(
                            deactivateId, false
                    );
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // Enrollment Menu
    static void enrollmentMenu() throws EntityNotFoundException {

        int choice;

        do {
            System.out.println("\n--- ENROLLMENT MANAGEMENT ---");
            System.out.println("1. Enroll Student");
            System.out.println("2. View Student Enrollments");
            System.out.println("3. Mark Completed");
            System.out.println("4. Cancel Enrollment");
            System.out.println("0. Back");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    int studentId =
                            readInt("Enter Student ID: ");

                    int courseId =
                            readInt("Enter Course ID: ");

                    enrollmentService.enrollStudent(
                            studentId, courseId
                    );
                    break;

                case 2:
                    int sid = readInt("Enter Student ID: ");

                    enrollmentService.listEnrollments(sid);
                    break;

                case 3:
                    int completedId =
                            readInt("Enter Enrollment ID: ");

                    enrollmentService.updateEnrollmentStatus(
                            completedId, "COMPLETED"
                    );
                    break;

                case 4:
                    int cancelledId =
                            readInt("Enter Enrollment ID: ");

                    enrollmentService.updateEnrollmentStatus(
                            cancelledId, "CANCELLED"
                    );
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // Safe integer input method
    static int readInt(String message) {

        while (true) {
            try {
                System.out.print(message);

                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid input! Please enter a valid number."
                );
            }
        }
    }
}

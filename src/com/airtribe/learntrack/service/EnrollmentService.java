package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class EnrollmentService {

    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {

        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void enrollStudent(int studentId, int courseId)
            throws EntityNotFoundException {

        Student student = studentService.findStudent(studentId);
        Course course = courseService.findCourse(courseId);

        if (!student.isActive() || !course.isActive()) {
            throw new IllegalArgumentException(
                    "Student and course must be active!"
            );
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId
        );

        enrollments.add(enrollment);

        System.out.println("Enrollment successful!");
    }

    public void listEnrollments(int studentId)
            throws EntityNotFoundException {

        studentService.findStudent(studentId);

        boolean found = false;

        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) {
                System.out.println(
                        "Enrollment ID: " + e.getId()
                                + " | Course ID: " + e.getCourseId()
                                + " | Date: " + e.getEnrollmentDate()
                                + " | Status: " + e.getStatus()
                );
                found = true;
            }
        }

        if (!found) {
            System.out.println("No enrollments found.");
        }
    }

    public void updateEnrollmentStatus(int id, String status) {

        for (Enrollment e : enrollments) {
            if (e.getId() == id) {

                e.setStatus(EnrollmentStatus.ACTIVE);
                System.out.println("Enrollment status updated!");
                return;
            }
        }

        System.out.println("Enrollment not found!");
    }

}

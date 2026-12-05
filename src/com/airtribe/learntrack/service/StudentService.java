package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(String firstName,String lastName,String email, String batch) {
        Student student = new Student(IdGenerator.getNextStudentId(),firstName,lastName,email,batch,true);
        students.add(student);
        System.out.println("Student added");
        student.getDisplayName();

    }
    public void removeStudent(int id) throws EntityNotFoundException {
        Student student = findStudent(id);
        student.setActive(false);
        System.out.println("Student deactivated");

    }
    public void updateStudent(int id,String email, String batch) throws EntityNotFoundException {
        Student student = findStudent(id);
        student.setEmail(email);
        student.setBatch(batch);
        System.out.println("Student details updated");

    }
    public ArrayList<Student> listStudents() {
        System.out.println("students list:");
        return students;

    }

    public Student findStudent(int id) throws EntityNotFoundException{
        for(Student student : students){
            if(student.getId() == id){
                return student;
            }
        }

        throw new EntityNotFoundException("Student not found with id:" + id);
    }

}

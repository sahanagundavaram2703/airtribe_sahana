package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class CourseService {

    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(String name, String description,int duration){
        Course course = new Course(IdGenerator.getNextCourseId(),name,description,duration);
        courses.add(course);
    }

    public ArrayList<Course> listCourses(){
        return courses;
    }

    public Course findCourse(int id) throws EntityNotFoundException {
        for(Course course : courses){
            if(course.getId() == id){
                return course;
            }
        }

        throw new EntityNotFoundException("Course id not found:" + id);
    }

    public void updateCourse(int id, boolean status) throws EntityNotFoundException {
        Course course = findCourse(id);
        course.setActive(status);
        System.out.println("Course status updated");


    }
}

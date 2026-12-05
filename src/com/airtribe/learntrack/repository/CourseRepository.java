package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.InvalidInputException;

import java.util.ArrayList;

public class CourseRepository {

    private ArrayList<Course> courses = new ArrayList<>();

    public void save(Course course) {
        if (course == null) {
            throw new InvalidInputException("Course cannot be null.");
        }
        courses.add(course);
    }

    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    public ArrayList<Course> findAll() {
        return new ArrayList<>(courses);
    }
}

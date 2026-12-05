package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class CourseService {

    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        String cleanName = InputValidator.requireText(courseName, "Course name");
        int validWeeks = InputValidator.requireValidDuration(durationInWeeks);
        String cleanDescription = description == null ? "" : description.trim();

        Course course = new Course(IdGenerator.getNextCourseId(),
                cleanName, cleanDescription, validWeeks);
        courseRepository.save(course);
        return course;
    }

    public ArrayList<Course> listCourses() {
        return courseRepository.findAll();
    }

    public Course findCourseById(int id) {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        return course;
    }

    public Course activateCourse(int id) {
        Course course = findCourseById(id);
        course.setActive(true);
        return course;
    }

    public Course deactivateCourse(int id) {
        Course course = findCourseById(id);
        course.setActive(false);
        return course;
    }
}

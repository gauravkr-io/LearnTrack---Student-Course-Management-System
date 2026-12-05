package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.InvalidInputException;

import java.util.ArrayList;

public class StudentRepository {

    private ArrayList<Student> students = new ArrayList<>();

    public void save(Student student) {
        if (student == null) {
            throw new InvalidInputException("Student cannot be null.");
        }
        students.add(student);
    }

    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> findAll() {
        return new ArrayList<>(students);
    }
}

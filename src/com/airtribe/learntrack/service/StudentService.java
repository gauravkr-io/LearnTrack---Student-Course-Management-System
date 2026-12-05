package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        String cleanFirstName = InputValidator.requireText(firstName, "First name");
        String cleanLastName = InputValidator.requireText(lastName, "Last name");
        String cleanEmail = InputValidator.requireEmail(email);
        String cleanBatch = InputValidator.requireText(batch, "Batch");

        Student student = new Student(IdGenerator.getNextStudentId(),
                cleanFirstName, cleanLastName, cleanEmail, cleanBatch);
        studentRepository.save(student);
        return student;
    }

    // same method name, used when the student has no email
    public Student addStudent(String firstName, String lastName, String batch) {
        String cleanFirstName = InputValidator.requireText(firstName, "First name");
        String cleanLastName = InputValidator.requireText(lastName, "Last name");
        String cleanBatch = InputValidator.requireText(batch, "Batch");

        Student student = new Student(IdGenerator.getNextStudentId(),
                cleanFirstName, cleanLastName, cleanBatch);
        studentRepository.save(student);
        return student;
    }

    public ArrayList<Student> listStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(int id) {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        return student;
    }

    public Student updateStudent(int id, String firstName, String lastName, String email, String batch) {
        Student student = findStudentById(id);
        student.setFirstName(InputValidator.requireText(firstName, "First name"));
        student.setLastName(InputValidator.requireText(lastName, "Last name"));
        student.setEmail(InputValidator.requireEmail(email));
        student.setBatch(InputValidator.requireText(batch, "Batch"));
        return student;
    }

    // records are never deleted, so enrollments always point to a real student
    public void removeStudent(int id) {
        deactivateStudent(id);
    }

    public Student deactivateStudent(int id) {
        Student student = findStudentById(id);
        student.setActive(false);
        return student;
    }
}

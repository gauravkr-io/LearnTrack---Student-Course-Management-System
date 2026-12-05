# LearnTrack - Student & Course Management System

LearnTrack is a console-based application built with Core Java. An admin can manage students, courses and enrollments from a simple menu. All data is kept in memory using `ArrayList`, so it is cleared when the program exits.

## Features

- **Students:** add a student, view all students, search by ID, deactivate a student
- **Courses:** add a course, view all courses, activate or deactivate a course
- **Enrollments:** enroll a student in a course, view enrollments of a student, mark an enrollment as completed or cancelled
- Invalid input (wrong menu option, text instead of a number, unknown IDs) shows a clear message and the program keeps running

## How to compile and run

You need a JDK installed (see [docs/Setup_Instructions.md](docs/Setup_Instructions.md)). Run these commands from the project root folder.

macOS / Linux:

```
mkdir out
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.Main
```

Windows (Command Prompt):

```
mkdir out
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
java -cp out com.airtribe.learntrack.Main
```

## Project structure

```
src/com/airtribe/learntrack/
    Main.java
    entity/        Person, Student, Course, Enrollment
    repository/    StudentRepository, CourseRepository, EnrollmentRepository
    service/       StudentService, CourseService, EnrollmentService
    exception/     EntityNotFoundException, InvalidInputException
    util/          IdGenerator, InputValidator
    constants/     AppConstants, MenuOptions
    enums/         EnrollmentStatus
docs/
    Setup_Instructions.md
    JVM_Basics.md
    Design_Notes.md
```

## Class diagram

```mermaid
classDiagram
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        ~buildFullName() String
        +getDisplayName() String
    }
    class Student {
        -String batch
        -boolean active
        +getDisplayName() String
    }
    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }
    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
    }
    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }
    class StudentRepository {
        -ArrayList~Student~ students
    }
    class CourseRepository {
        -ArrayList~Course~ courses
    }
    class EnrollmentRepository {
        -ArrayList~Enrollment~ enrollments
    }
    class StudentService {
        +addStudent() Student
        +listStudents() ArrayList
        +findStudentById(int) Student
        +updateStudent() Student
        +removeStudent(int)
        +deactivateStudent(int) Student
    }
    class CourseService {
        +addCourse() Course
        +listCourses() ArrayList
        +findCourseById(int) Course
        +activateCourse(int) Course
        +deactivateCourse(int) Course
    }
    class EnrollmentService {
        +enrollStudent(int, int) Enrollment
        +getEnrollmentsForStudent(int) ArrayList
        +markCompleted(int) Enrollment
        +markCancelled(int) Enrollment
    }
    class IdGenerator {
        -int studentIdCounter
        -int courseIdCounter
        -int enrollmentIdCounter
        +getNextStudentId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }
    class InputValidator {
        +parseInt(String)$ int
        +requireText(String, String)$ String
        +requireEmail(String)$ String
        +requireValidDuration(int)$ int
    }
    class EntityNotFoundException
    class InvalidInputException
    class Main

    Person <|-- Student
    Enrollment --> EnrollmentStatus
    StudentRepository o-- Student
    CourseRepository o-- Course
    EnrollmentRepository o-- Enrollment
    StudentService --> StudentRepository
    CourseService --> CourseRepository
    EnrollmentService --> EnrollmentRepository
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    StudentService ..> InputValidator
    CourseService ..> InputValidator
    StudentService ..> EntityNotFoundException
    CourseService ..> EntityNotFoundException
    EnrollmentService ..> EntityNotFoundException
    EnrollmentService ..> InvalidInputException
    InputValidator ..> InvalidInputException
    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
```

## Documentation

- [Setup Instructions](docs/Setup_Instructions.md)
- [JVM Basics](docs/JVM_Basics.md)
- [Design Notes](docs/Design_Notes.md)

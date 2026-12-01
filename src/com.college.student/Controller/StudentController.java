package com.college.student.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.college.student.Model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    
    private ArrayList<Student> students = new ArrayList<>();

   
    public StudentController() {

        students.add(new Student(101, "Rahul", 21,
                "Male", "CSE", "rahul@gmail.com", 85.5));

        students.add(new Student(102, "Priya", 20,
                "Female", "ECE", "priya@gmail.com", 92.0));

        students.add(new Student(103, "Arun", 22,
                "Male", "CSE", "arun@gmail.com", 78.5));

        students.add(new Student(104, "Sneha", 21,
                "Female", "IT", "sneha@gmail.com", 88.0));
    }

    
    @GetMapping
    public ArrayList<Student> getAllStudents() {

        return students;
    }

   
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {
                return s;
            }
        }

        return "Student not found";
    }


    @GetMapping("/department")
    public List<Student> getStudentsByDepartment(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }


    @GetMapping("/search")
    public List<Student> searchStudentByName(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getStudentName().toLowerCase()
                    .contains(name.toLowerCase())) {

                result.add(s);
            }
        }

        return result;
    }


    @GetMapping("/filter")
    public List<Student> filterStudentsByMarks(
            @RequestParam double minMarks) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getMarks() > minMarks) {
                result.add(s);
            }
        }

        return result;
    }


    @PostMapping
    public String addStudent(@RequestBody Student student) {

        for (Student s : students) {

            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);

        return "Student added successfully";
    }

    
    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }

   
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                students.remove(s);

                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }


    @GetMapping("/count")
    public int countStudents() {

        return students.size();
    }


    @GetMapping("/topper")
    public List<Student> getTopStudents() {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getMarks() > 90) {
                result.add(s);
            }
        }

        return result;
    }

    
    @GetMapping("/filter/department-gender")
    public List<Student> filterByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getDepartment().equalsIgnoreCase(department)
                    && s.getGender().equalsIgnoreCase(gender)) {

                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/highest")
    public Object getHighestMarksStudent() {

        if (students.isEmpty()) {
            return "No students available";
        }

        Student highest = students.get(0);

        for (Student s : students) {

            if (s.getMarks() > highest.getMarks()) {
                highest = s;
            }
        }

        return highest;
    }

  
    @GetMapping("/average")
    public double getAverageMarks() {

        if (students.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        return total / students.size();
    }
}
package com.college.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CollegeStudentManagementApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                CollegeStudentManagementApplication.class, args);

        System.out.println("College Student Management API Started");
    }
}
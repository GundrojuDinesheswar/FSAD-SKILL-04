package com.klu.main;

import com.klu.model.Student;

public class StudentMain {

    public static void main(String[] args) {

        // Manually creating object and giving values
        Student s = new Student(101, "Rohith", "Full Stack Development", 3);

        // Printing values
        s.displayStudent();
    }
}
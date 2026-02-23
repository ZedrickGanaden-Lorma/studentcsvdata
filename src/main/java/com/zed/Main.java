package com.zed;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import com.zed.model.Student;

public class Main {
    public static Student parseLineStudent(String line) {
        Student s = null;
        String[] data = line.split(",");
        s = new Student(data[0], Integer.parseInt(data[1]), data[2]);
        return s;
    }

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        System.out.println(new File("data/students.csv").getAbsolutePath());
        try (Scanner scanner = new Scanner(new File("data/students.csv"))) {
            scanner.nextLine();
            while (scanner.hasNextLine()) {
                Student s = parseLineStudent(scanner.nextLine());
                students.add(s);
                s.greet();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        System.out.printf("%10s %5s %10s%n", "Full name", "Age", "Course");
        for (Student s : students) {
            System.out.printf("%10s %5s %10s", s.fullname, s.age, s.course);
        }
    }
}
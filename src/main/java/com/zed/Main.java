package com.zed;

import java.io.File;
import java.io.FileNotFoundException;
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
        Student student;
        System.out.println(new File("data/students.csv").getAbsolutePath());
        try (Scanner scanner = new Scanner(new File("data/students.csv"))) {
            if (scanner.hasNextLine()) {
                student = parseLineStudent(scanner.nextLine());
                student.greet();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
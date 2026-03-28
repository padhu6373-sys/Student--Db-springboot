package com.springboot.project.Service.impl;

import com.springboot.project.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;


@SpringBootApplication
public class StudentDatabaseMain implements CommandLineRunner {

    @Autowired
    private StudentService service;

    public static void main(String[] args) {
        SpringApplication.run(StudentDatabaseMain.class, args);
    }

    @Override
    public void run(String... args) {
        start();
    }

    private void start() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add");
            System.out.println("2. Delete");
            System.out.println("3. Find One");
            System.out.println("4. Find All");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> service.addStudent();
                case 2 -> service.deleteStudent();
                case 3 -> service.findStudent();
                case 4 -> service.findAllStudents();
                case 5 -> System.exit(0);
            }
        }
    }
}
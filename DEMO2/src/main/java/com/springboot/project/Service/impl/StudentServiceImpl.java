package com.springboot.project.service.impl;


import com.springboot.project.dto.StudentDTO;
import com.springboot.project.enums.Gender;
import com.springboot.project.repository.impl.RepositoryImpl;
import com.springboot.project.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private RepositoryImpl repo;

    Scanner sc = new Scanner(System.in);

    public void addStudent() {
        StudentDTO s = new StudentDTO();

        System.out.println("Enter name:");
        s.setName(sc.next());

        System.out.println("Enter gender:");
        s.setGender(Gender.valueOf(sc.next()));

        System.out.println("Enter reg no:");
        s.setRegNo(sc.next());

        System.out.println("Enter email:");
        s.setEmail(sc.next());

        s.setDob(new Date());

        repo.insert(s);
    }

    public void deleteStudent() {
        System.out.println("Enter reg no:");
        repo.delete(sc.next());
    }

    public void findStudent() {
        System.out.println("Enter reg no:");
        System.out.println(repo.findOne(sc.next()));
    }

    public void findAllStudents() {
        List<StudentDTO> list = repo.findAll();
        list.forEach(System.out::println);
    }
}
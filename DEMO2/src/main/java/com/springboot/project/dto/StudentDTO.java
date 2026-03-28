package com.springboot.project.dto;

import com.springboot.project.enums.Gender;

import java.util.Date;

public class StudentDTO {
    private int serialNo;
    private String name;
    private Gender gender;
    private String regNo;
    private String email;
    private Date Dob;

    public int getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public Date getDob() {
        return Dob;
    }

    public void setDob(Date dob) {
        Dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "StudentDTO{" +
                "serialNo=" + serialNo +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                ", regNo='" + regNo + '\'' +
                ", email='" + email + '\'' +
                ", Dob=" + Dob +
                '}';
    }
}
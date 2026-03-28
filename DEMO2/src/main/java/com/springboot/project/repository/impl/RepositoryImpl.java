package com.springboot.project.repository.impl;


import com.springboot.project.dto.StudentDTO;
import com.springboot.project.enums.Gender;
import com.springboot.project.repository.util.RepositoryUtil;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class RepositoryImpl {

    public void insert(StudentDTO s) {
        try (Connection con = RepositoryUtil.getConnection()) {

            String sql = "INSERT INTO studentDetail(name, gender, register_no, email, dob) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getGender().toString());
            ps.setString(3, s.getRegNo());
            ps.setString(4, s.getEmail());
            ps.setDate(5, new java.sql.Date(s.getDob().getTime()));

            ps.executeUpdate();
            System.out.println("Inserted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(String regNo) {
        try (Connection con = RepositoryUtil.getConnection()) {

            String sql = "DELETE FROM studentDetail WHERE register_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, regNo);

            ps.executeUpdate();
            System.out.println("Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public StudentDTO findOne(String regNo) {
        try (Connection con = RepositoryUtil.getConnection()) {

            String sql = "SELECT * FROM studentDetail WHERE register_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, regNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                StudentDTO s = new StudentDTO();
                s.setSerialNo(rs.getInt("s_no"));
                s.setName(rs.getString("name"));
                s.setGender(Gender.valueOf(rs.getString("gender")));
                s.setRegNo(rs.getString("register_no"));
                s.setEmail(rs.getString("email"));
                s.setDob(rs.getDate("dob"));
                return s;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<StudentDTO> findAll() {
        List<StudentDTO> list = new ArrayList<>();

        try (Connection con = RepositoryUtil.getConnection()) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM studentDetail");

            while (rs.next()) {
                StudentDTO s = new StudentDTO();
                s.setSerialNo(rs.getInt("s_no"));
                s.setName(rs.getString("name"));
                s.setGender(Gender.valueOf(rs.getString("gender")));
                s.setRegNo(rs.getString("register_no"));
                s.setEmail(rs.getString("email"));
                s.setDob(rs.getDate("dob"));
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
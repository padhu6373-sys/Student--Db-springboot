package com.springboot.project.repository.util;


import java.sql.Connection;
import java.sql.DriverManager;

public class RepositoryUtil {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student",
                    "root",
                    "2005"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
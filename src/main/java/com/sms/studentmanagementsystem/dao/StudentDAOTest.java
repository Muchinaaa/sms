/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sms.studentmanagementsystem.dao;

/**
 *
 * @author MG
 */
import com.sms.studentmanagementsystem.model.Student;
import com.sms.studentmanagementsystem.util.DBConnection;

import java.sql.*;
import java.util.*;

public class StudentDAOTest {
    public static void main(String[] args) {
        StudentDao dao = new StudentDao();
        Student s = new Student();
        s.setRegNo("REG001");
        s.setFullName("Mike Were");
        s.setCourse("Mathematics");
        s.setYear(1);
        dao.addStudent(s);
    }
    public List<Student> getAllStudents() {
    List<Student> list = new ArrayList<>();
    String sql = "SELECT * FROM students";

    try (Connection conn = DBConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setRegNo(rs.getString("reg_no"));
            s.setFullName(rs.getString("full_name"));
            s.setCourse(rs.getString("course"));
            s.setYear(rs.getInt("study_year")); // important
            list.add(s);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

    
}

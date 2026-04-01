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
import java.util.*;





public class StudentDAOReadTest {
     public static void main(String[] args) {
        StudentDao dao = new StudentDao();
        List<Student> students = dao.getAllStudents();

        for (Student s : students) {
            System.out.println(
                s.getRegNo() + " | " +
                s.getFullName() + " | " +
                s.getCourse() + " | Year " +
                s.getYear()
            );
        }
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sms.studentmanagementsystem.util;

/**
 *
 * @author MG
 */
import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
    public static Connection getConnection() throws Exception{
        System.out.println("Connectiing to DB jdbccjjjjfj");
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/sms_db","root","MUCHINA");
        
    }
    public static void main(String[] args){
        try(Connection conn =getConnection()){
            System.out.println("Database connected!!");
        } catch(Exception e){
            e.printStackTrace();
        }
    }
    
    
}

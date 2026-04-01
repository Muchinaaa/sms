/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sms.studentmanagementsystem.model;

/**
 *
 * @author MG
 */
public class Student {
    private int id;
    private String regNo;
    private String fullName;
    private String course;
    private int year;
    private String phone;
    private String email;
    private String address;
    
    //addedd
    private int userId;
    
    public Student(){ }
    public Student(int id,String regNo,String fullname,String course,int year){
        this.id= id;
        this.regNo= regNo;
        this.fullName = fullName;
        this.course= course;
        this.year=year;
    }
    
    //getters and setters
    public int getId(){
        return id;
    }
    public  void setId(int id){
       this.id=id;
    }
    public String getRegNo() { 
        return regNo;
    }
    public void setRegNo(String regNo) { 
        this.regNo = regNo; 
    }

    public String getFullName() {
        return fullName; }
    public void setFullName(String fullName) {
        this.fullName = fullName; 
    }

    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course; 
    }

    public int getYear() { 
        return year; 
    }
    public void setYear(int year){ 
        this.year = year; 
    }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getUserId(){ return  userId ;}
    public void setUserId(int userId){ this.userId =userId;}
}

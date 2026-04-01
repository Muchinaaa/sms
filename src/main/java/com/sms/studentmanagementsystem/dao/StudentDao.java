package com.sms.studentmanagementsystem.dao;

import com.sms.studentmanagementsystem.model.Student;
import com.sms.studentmanagementsystem.model.User;
import com.sms.studentmanagementsystem.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * StudentDao handles all database operations for the students table,
 * including CRUD, search, profile updates, and linked user management.
 */
public class StudentDao {

    // =========================
    // CREATE / INSERT
    // =========================
    public void addStudent(Student s) {
        String sql = "INSERT INTO students (reg_no, full_name, course, study_year, user_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, s.getRegNo());
            stmt.setString(2, s.getFullName());
            stmt.setString(3, s.getCourse());
            stmt.setInt(4, s.getYear());
            stmt.setInt(5, s.getUserId()); // important

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // READ / FETCH
    // =========================
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToStudent(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            Logger.getLogger(StudentDao.class.getName()).log(Level.SEVERE, null, ex);
        }

        return list;
    }

    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        Student student = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                student = mapResultSetToStudent(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return student;
    }

    public Student getStudentByUserId(int userId) {
        String sql = "SELECT * FROM students WHERE user_id = ?";
        Student student = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                student = mapResultSetToStudent(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return student;
    }

    public List<Student> searchStudents(String keyword) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE full_name LIKE ? OR reg_no LIKE ? OR course LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToStudent(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // UPDATE
    // =========================
    public void updateStudent(Student s) {
        String sql = "UPDATE students SET reg_no=?, full_name=?, course=?, study_year=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, s.getRegNo());
            stmt.setString(2, s.getFullName());
            stmt.setString(3, s.getCourse());
            stmt.setInt(4, s.getYear());
            stmt.setInt(5, s.getId());

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStudentProfile(int userId, String course, int year, String phone, String email, String address) {
        String sql = "UPDATE students SET course=?, study_year=?, phone=?, email=?, address=? WHERE user_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, course);
            stmt.setInt(2, year);
            stmt.setString(3, phone);
            stmt.setString(4, email);
            stmt.setString(5, address);
            stmt.setInt(6, userId);

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // DELETE
    // =========================
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudentAndUser(int studentId) {
        String getUserSql = "SELECT user_id FROM students WHERE id = ?";
        String deleteStudentSql = "DELETE FROM students WHERE id = ?";
        String deleteUserSql = "DELETE FROM users WHERE id = ?";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            int userId = 0;
            // Get linked user_id
            try (PreparedStatement ps = conn.prepareStatement(getUserSql)) {
                ps.setInt(1, studentId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    userId = rs.getInt("user_id");
                }
            }

            // Delete student
            try (PreparedStatement ps = conn.prepareStatement(deleteStudentSql)) {
                ps.setInt(1, studentId);
                ps.executeUpdate();
            }

            // Delete linked user
            if (userId > 0) {
                try (PreparedStatement ps = conn.prepareStatement(deleteUserSql)) {
                    ps.setInt(1, userId);
                    ps.executeUpdate();
                }
            }

            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();
            try {
                if (conn != null) conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // =========================
    // USER UPDATE (optional)
    // =========================
    public void updateUser(User user) {
        String sql = "UPDATE users SET username=?, role=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getRole());
            stmt.setInt(3, user.getId());

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // HELPER METHOD
    // =========================
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setId(rs.getInt("id"));
        s.setRegNo(rs.getString("reg_no"));
        s.setFullName(rs.getString("full_name"));
        s.setCourse(rs.getString("course"));
        s.setYear(rs.getInt("study_year"));
        s.setUserId(rs.getInt("user_id"));
        s.setPhone(rs.getString("phone"));
        s.setEmail(rs.getString("email"));
        s.setAddress(rs.getString("address"));
        return s;
    }
}

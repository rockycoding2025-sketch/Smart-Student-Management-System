package dao;

import database.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentDAO {

    public boolean addStudent(Student student) {
        String query = "INSERT INTO students (id, name, department, course, semester, marks, grade, attendance, attendance_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return false;
        
        try (conn; PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, student.getId());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getDepartment());
            pstmt.setString(4, student.getCourse());
            pstmt.setInt(5, student.getSemester());
            pstmt.setDouble(6, student.getMarks());
            pstmt.setString(7, student.getGrade());
            pstmt.setDouble(8, student.getAttendance());
            pstmt.setString(9, student.getAttendanceStatus());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            return false;
        }
    }

    public void viewAllStudents() {
        String query = "SELECT * FROM students";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        
        try (conn;
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
             
            printTableHeader();
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                printStudentRow(rs);
            }
            if (!hasData) {
                System.out.println("No students found in the database.");
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching students: " + e.getMessage());
        }
    }

    public void searchStudent(String searchTerm) {
        String query = "SELECT * FROM students WHERE id = ? OR name LIKE ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        
        try (conn;
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            // Try parsing as ID first
            try {
                int id = Integer.parseInt(searchTerm);
                pstmt.setInt(1, id);
            } catch (NumberFormatException e) {
                pstmt.setInt(1, -1); // Unlikely ID
            }
            pstmt.setString(2, "%" + searchTerm + "%");
            
            try (ResultSet rs = pstmt.executeQuery()) {
                printTableHeader();
                boolean hasData = false;
                while (rs.next()) {
                    hasData = true;
                    printStudentRow(rs);
                }
                if (!hasData) {
                    System.out.println("No student found with ID or Name: " + searchTerm);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching student: " + e.getMessage());
        }
    }

    public boolean updateStudent(int id, double newMarks, String newGrade, double newAttendance, String newAttendanceStatus, String newDepartment, int newSemester) {
        String query = "UPDATE students SET marks = ?, grade = ?, attendance = ?, attendance_status = ?, department = ?, semester = ? WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return false;
        
        try (conn;
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setDouble(1, newMarks);
            pstmt.setString(2, newGrade);
            pstmt.setDouble(3, newAttendance);
            pstmt.setString(4, newAttendanceStatus);
            pstmt.setString(5, newDepartment);
            pstmt.setInt(6, newSemester);
            pstmt.setInt(7, id);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating student: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return false;
        
        try (conn;
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }

    public void sortStudentsByMarks() {
        String query = "SELECT * FROM students ORDER BY marks DESC";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        
        try (conn;
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
             
            printTableHeader();
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                printStudentRow(rs);
            }
            if (!hasData) {
                System.out.println("No students found.");
            }
            
        } catch (SQLException e) {
            System.err.println("Error sorting students: " + e.getMessage());
        }
    }
    
    public void filterStudentsByDepartment(String department) {
        String query = "SELECT * FROM students WHERE department LIKE ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        
        try (conn;
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setString(1, "%" + department + "%");
            
            try (ResultSet rs = pstmt.executeQuery()) {
                printTableHeader();
                boolean hasData = false;
                while (rs.next()) {
                    hasData = true;
                    printStudentRow(rs);
                }
                if (!hasData) {
                    System.out.println("No students found in department: " + department);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error filtering students: " + e.getMessage());
        }
    }

    public void viewTopStudents(int limit) {
        String query = "SELECT * FROM students ORDER BY marks DESC LIMIT ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        
        try (conn;
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, limit);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                printTableHeader();
                boolean hasData = false;
                while (rs.next()) {
                    hasData = true;
                    printStudentRow(rs);
                }
                if (!hasData) {
                    System.out.println("No students found.");
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching top students: " + e.getMessage());
        }
    }

    public Student getStudentById(int id) {
        String query = "SELECT * FROM students WHERE id = ?";
        Connection conn = DBConnection.getConnection();
        if (conn == null) return null;
        
        try (conn;
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Student student = new Student();
                    student.setId(rs.getInt("id"));
                    student.setName(rs.getString("name"));
                    student.setDepartment(rs.getString("department"));
                    student.setCourse(rs.getString("course"));
                    student.setSemester(rs.getInt("semester"));
                    student.setMarks(rs.getDouble("marks"));
                    student.setGrade(rs.getString("grade"));
                    student.setAttendance(rs.getDouble("attendance"));
                    student.setAttendanceStatus(rs.getString("attendance_status"));
                    return student;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error fetching student by ID: " + e.getMessage());
        }
        return null;
    }

    private void printTableHeader() {
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-5s | %-20s | %-15s | %-10s | %-8s | %-6s | %-5s | %-10s | %-15s%n",
                "ID", "Name", "Department", "Course", "Semester", "Marks", "Grade", "Attendance", "Status");
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
    }

    private void printStudentRow(ResultSet rs) throws SQLException {
        System.out.printf("%-5d | %-20s | %-15s | %-10s | %-8d | %-6.2f | %-5s | %-10.2f | %-15s%n",
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("department"),
                rs.getString("course"),
                rs.getInt("semester"),
                rs.getDouble("marks"),
                rs.getString("grade") != null ? rs.getString("grade") : "-",
                rs.getDouble("attendance"),
                rs.getString("attendance_status") != null ? rs.getString("attendance_status") : "-");
    }
}

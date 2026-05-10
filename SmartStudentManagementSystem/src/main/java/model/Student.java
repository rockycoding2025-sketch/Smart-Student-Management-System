package model;

public class Student {
    private int id;
    private String name;
    private String department;
    private String course;
    private int semester;
    private double marks;
    private String grade;
    private double attendance;
    private String attendanceStatus;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(int id, String name, String department, String course, int semester, double marks, double attendance) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.course = course;
        this.semester = semester;
        this.marks = marks;
        this.attendance = attendance;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public double getAttendance() {
        return attendance;
    }

    public void setAttendance(double attendance) {
        this.attendance = attendance;
    }

    public String getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(String attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }

    @Override
    public String toString() {
        return String.format("%-5d | %-20s | %-15s | %-10s | %-8d | %-6.2f | %-5s | %-10.2f | %-15s",
                id, name, department, course, semester, marks, (grade != null ? grade : "-"), attendance, (attendanceStatus != null ? attendanceStatus : "-"));
    }
}

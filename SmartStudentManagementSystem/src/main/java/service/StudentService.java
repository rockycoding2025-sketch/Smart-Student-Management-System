package service;

import model.Student;

public class StudentService {

    /**
     * Calculates the grade based on marks.
     * 90+ -> A
     * 75+ -> B
     * 60+ -> C
     * Below 60 -> D
     */
    public String calculateGrade(double marks) {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else {
            return "D";
        }
    }

    /**
     * Calculates attendance eligibility.
     * 75% or above -> Eligible
     * Below 75% -> Not Eligible
     */
    public String calculateAttendanceStatus(double attendance) {
        if (attendance >= 75.0) {
            return "Eligible";
        } else {
            return "Not Eligible";
        }
    }

    /**
     * Validates student data before adding/updating.
     */
    public boolean validateStudentData(Student student) {
        if (student.getMarks() < 0 || student.getMarks() > 100) {
            System.out.println("Error: Marks must be between 0 and 100.");
            return false;
        }
        if (student.getAttendance() < 0 || student.getAttendance() > 100) {
            System.out.println("Error: Attendance percentage must be between 0 and 100.");
            return false;
        }
        if (student.getSemester() <= 0 || student.getSemester() > 10) {
            System.out.println("Error: Invalid semester.");
            return false;
        }
        return true;
    }

    /**
     * Applies business logic to update the student's derived fields (grade, attendance status).
     */
    public void applyBusinessLogic(Student student) {
        String grade = calculateGrade(student.getMarks());
        student.setGrade(grade);

        String status = calculateAttendanceStatus(student.getAttendance());
        student.setAttendanceStatus(status);
    }
}

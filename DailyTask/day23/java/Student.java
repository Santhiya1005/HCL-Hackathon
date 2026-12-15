
package javaassessment;

public class Student {

    private int studentId;
    private String studentName;
    private String department;
    private int semester;
    private double marks;
    private double attendance;

    public Student(int studentId, String studentName, String department,
                   int semester, double marks, double attendance) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.marks = marks;
        this.attendance = attendance;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public double getMarks() {
        return marks;
    }

    public double getAttendance() {
        return attendance;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId +
                ", Name: " + studentName +
                ", Department: " + department +
                ", Semester: " + semester +
                ", Marks: " + marks +
                ", Attendance: " + attendance + "%";
    }
}

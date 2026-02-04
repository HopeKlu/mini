package abstraction;

import encapsulation.Student;

public class Main {

    public static void main(String[] args) {
        GraduateStudent graduateStudent = new GraduateStudent();
        UndergraduateStudent undergraduateStudent = new UndergraduateStudent();

        showStudentDetails(graduateStudent);
        showStudentDetails(undergraduateStudent);
       // UndergraduateStudent.MAXIMUM_SCORE
        // GraduateStudent.MAXIMUM_SCORE

        Student student = new Student();
    }

    public static void showStudentDetails(IStudent student) {
        student.studentDetails();
    }

    public static void showStudentDetails(AbstractStudent student) {
        student.printStudentInfo();
    }
}

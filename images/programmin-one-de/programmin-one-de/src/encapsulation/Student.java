package encapsulation;

import java.util.Date;

public class Student {

    //object variables/ attributes / fields / properties
    //all attributes start of as private or protected
    private String name;
    private String studentId;
    private String gender;
    private Date dateOfBirth; //camel-case

    //constructors
    // bear the same name as the class
    // defined as regular methods, but they do not have a return type
    // not even void

    //default constructor or the no-arg constructor
    public Student(){
        this("kofi","1023940","male", null);
    }

    public Student(String name, String studentId, String gender, Date dateOfBirth){
        setName(name);//this.name = name;
        setStudentId(studentId);//this.studentId = studentId;
        setGender(gender);//this.gender = gender;
        setDateOfBirth(dateOfBirth);//this.dateOfBirth = dateOfBirth;
    }

    public Student(String name, String studentId, String gender){
        this(name, studentId, gender, null);
    }


    //getters and setters


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    //behaviors/methods
    //<vis. mod> <return type> <name> (<args>) {}
    public void takeExam(String examPin, String courseCode) {
        System.out.println("Exam started for " + courseCode + " with Pin: " + examPin);
    }

    public boolean addCourse(String courseCode) {
        return false;
    }

    public boolean removeCourse(String courseCode) {
        return false;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("StudentId: " + studentId);
        System.out.println("Gender: " + gender);
        System.out.println("Date of Birth: " + dateOfBirth);
    }
}

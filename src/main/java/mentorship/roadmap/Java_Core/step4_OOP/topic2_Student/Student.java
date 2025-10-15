package mentorship.roadmap.Java_Core.step4_OOP.topic2_Student;

import mentorship.roadmap.Java_Core.step4_OOP.topic1_Person.Person;

public class Student extends Person {

    private String studentId;

    public Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    @Override
    public void displayInfo() {
        System.out.printf("Name: %s, Age: %d, Student ID: %s\n", getName(), getAge(), getStudentId());
    }
}

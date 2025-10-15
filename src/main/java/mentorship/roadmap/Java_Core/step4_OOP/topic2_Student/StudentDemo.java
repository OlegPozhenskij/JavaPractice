package mentorship.roadmap.Java_Core.step4_OOP.topic2_Student;

import mentorship.roadmap.Java_Core.step4_OOP.topic1_Person.Person;

public class StudentDemo {
    public static void main(String[] args) {
        Person person1 = new Student("Max", 25, "Id12332321");
        person1.displayInfo();
    }
}

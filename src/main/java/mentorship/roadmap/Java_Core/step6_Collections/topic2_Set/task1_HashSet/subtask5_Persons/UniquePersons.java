package mentorship.roadmap.Java_Core.step6_Collections.topic2_Set.task1_HashSet.subtask5_Persons;

import java.util.HashSet;

public class UniquePersons {
    public static void main(String[] args) {
        HashSet<Person> people = new HashSet<>();
        people.add(new Person("oleg", "24"));
        people.add(new Person("olegs", "22"));
        people.add(new Person("oleg", "24"));
        System.out.println(people);
    }
}

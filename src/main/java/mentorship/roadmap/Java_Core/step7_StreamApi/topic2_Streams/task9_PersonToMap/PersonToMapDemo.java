package mentorship.roadmap.Java_Core.step7_StreamApi.topic2_Streams.task9_PersonToMap;

import java.util.List;
import java.util.stream.Collectors;

public class PersonToMapDemo {
    public static void main(String[] args) {
        List<Person> people = List.of(new Person("oleg", 12),
                new Person("dan", 22),
                new Person("nika", 33));
        people.stream()
                .collect(Collectors.toMap(Person::name, Person::age))
                .forEach((name, age) -> System.out.println(name + " " + age));
    }
}

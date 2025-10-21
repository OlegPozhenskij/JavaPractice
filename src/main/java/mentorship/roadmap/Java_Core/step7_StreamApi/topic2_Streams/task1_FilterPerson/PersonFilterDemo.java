package mentorship.roadmap.Java_Core.step7_StreamApi.topic2_Streams.task1_FilterPerson;

import java.util.List;

public class PersonFilterDemo {
    public static void main(String[] args) {
        List<Person> people = List.of(new Person("Oleg", 12),
                new Person("Nick", 16),
                new Person("Dan", 33),
                new Person("Gleb", 45));

        people.stream()
                .filter(x -> x.age() > 30)
                .forEach(System.out::println);
    }
}

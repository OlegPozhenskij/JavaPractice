package mentorship.roadmap.Java_Core.step7_StreamApi.topic2_Streams.task10_PersonSort;


import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class PersonSortDemo {
    public static void main(String[] args) {
        List<Person> people = List.of(new Person("oleg", 12),
                new Person("dan", 22),
                new Person("nika", 33));
        people.stream()
                .sorted(Comparator.comparingInt(Person::age)
                        .thenComparing(Person::name))
                .toList()
                .forEach(System.out::println);
    }
}

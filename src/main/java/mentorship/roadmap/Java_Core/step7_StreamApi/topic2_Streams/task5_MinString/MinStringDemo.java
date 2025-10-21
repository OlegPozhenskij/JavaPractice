package mentorship.roadmap.Java_Core.step7_StreamApi.topic2_Streams.task5_MinString;

import java.util.Comparator;
import java.util.List;

public class MinStringDemo {
    public static void main(String[] args) {
        List<String> strings = List.of("elephant", "cat", "hippopotamus", "do", "lion");
        System.out.println(strings.stream().min(Comparator.comparingInt(String::length)).orElse("No words"));
    }
}

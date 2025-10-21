package mentorship.roadmap.Java_Core.step7_StreamApi.topic2_Streams.task3_GroupWords;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupWordsDemo {
    public static void main(String[] args) {
        List<String> list = List.of("apple", "ant", "banana", "berry", "cherry", "carrot");
        Map<Character, List<String>> mapStr = list.stream().collect(Collectors.groupingBy(str -> str.charAt(0)));
        mapStr.forEach((letter, wordList) -> System.out.println(letter + " " + wordList));
        System.out.println("");
        for (Map.Entry<Character, List<String>> m : mapStr.entrySet()) {
            System.out.println(m.getKey() + " " + m.getValue());
        }
    }
}

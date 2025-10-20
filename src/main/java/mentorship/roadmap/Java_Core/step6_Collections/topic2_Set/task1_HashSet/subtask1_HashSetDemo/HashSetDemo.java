package mentorship.roadmap.Java_Core.step6_Collections.topic2_Set.task1_HashSet.subtask1_HashSetDemo;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("apple");
        set.add("banana");
        set.add("orange");
        set.add("apple");
        set.forEach(System.out::println);
    }
}

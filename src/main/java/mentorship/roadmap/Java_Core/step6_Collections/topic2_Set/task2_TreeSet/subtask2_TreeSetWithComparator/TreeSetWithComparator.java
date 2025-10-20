package mentorship.roadmap.Java_Core.step6_Collections.topic2_Set.task2_TreeSet.subtask2_TreeSetWithComparator;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetWithComparator {
    public static void main(String[] args) {
        Set<String> set = new TreeSet<>(Comparator.reverseOrder());
        set.add("apple");
        set.add("banana");
        set.add("orange");
        System.out.println(set);
    }
}

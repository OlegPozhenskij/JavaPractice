package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task2_LinkedList.subtask4_IteratorRemovalDemo;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class IteratorRemovalDemo {
    public static void main(String[] args) {
        List<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.removeIf(integer -> integer % 2 == 0);
    }
}

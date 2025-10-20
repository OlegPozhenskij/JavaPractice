package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task2_LinkedList.subtask1_LinkedListDemo;

import java.util.LinkedList;
import java.util.List;
import java.util.function.Consumer;

public class LinkedListDemo {
    public static void main(String[] args) {
        List<String> list = new LinkedList<>();
        list.add("one");
        list.add("two");
        list.add("three");
        list.addFirst("4");
        list.addLast("0");
        System.out.println(list);
        list.removeFirst();
        list.removeLast();
        list.forEach(System.out::println);
    }
}

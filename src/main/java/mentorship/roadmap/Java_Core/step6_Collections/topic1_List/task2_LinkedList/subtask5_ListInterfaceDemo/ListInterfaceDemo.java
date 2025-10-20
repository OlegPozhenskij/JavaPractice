package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task2_LinkedList.subtask5_ListInterfaceDemo;

import java.util.LinkedList;
import java.util.List;

public class ListInterfaceDemo {
    public static void main(String[] args) {
        List<String> list = new LinkedList<>();
        list.add(0, "234");
        list.add(1, "456");
        list.add(2, "678");
        list.set(1, "444");
        list.remove(0);
        list.forEach(System.out::println);
    }
}

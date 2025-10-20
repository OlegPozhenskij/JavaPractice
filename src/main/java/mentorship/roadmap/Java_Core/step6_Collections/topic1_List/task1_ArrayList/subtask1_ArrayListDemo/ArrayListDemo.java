package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task1_ArrayList.subtask1_ArrayListDemo;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(4);
        list.add(20);
        list.add(100);
        list.remove(3);
        System.out.println(list.contains(3));
        for (int i : list) {
            System.out.println(i);
        }
    }
}

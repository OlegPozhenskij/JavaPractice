package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task1_ArrayList.subtask6_ArrayListSort;

import java.util.ArrayList;
import java.util.List;

public class SortedArrayListDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(2);
        list.add(6);
        list.add(4);
        System.out.println(list);
        list.sort(Integer::compareTo);
        System.out.println(list);
    }
}

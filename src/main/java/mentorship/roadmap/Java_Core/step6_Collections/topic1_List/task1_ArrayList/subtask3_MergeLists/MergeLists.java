package mentorship.roadmap.Java_Core.step6_Collections.topic1_List.task1_ArrayList.subtask3_MergeLists;

import java.util.ArrayList;
import java.util.List;

public class MergeLists {
    public static void main(String[] args) {
        List<String> first = new ArrayList<>();
        List<Integer> second = new ArrayList<>();
        first.add("asd");
        first.add("zxc");
        second.add(1);
        second.remove(Integer.valueOf(1));
        first.remove("asd");
        first.remove(1);
        System.out.println(first);
    }
}

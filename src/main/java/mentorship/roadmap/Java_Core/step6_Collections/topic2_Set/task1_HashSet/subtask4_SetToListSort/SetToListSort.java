package mentorship.roadmap.Java_Core.step6_Collections.topic2_Set.task1_HashSet.subtask4_SetToListSort;

import java.util.ArrayList;
import java.util.HashSet;

public class SetToListSort {
    public static void main(String[] args) {
        HashSet<String> s = new HashSet<>();
        s.add("1");
        s.add("3");
        s.add("2");
        ArrayList<String> arr = new ArrayList<>(s);
        arr.sort(String::compareTo);
        System.out.println(arr);
    }
}

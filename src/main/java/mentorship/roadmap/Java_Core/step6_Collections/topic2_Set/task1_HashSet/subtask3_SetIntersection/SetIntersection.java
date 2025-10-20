package mentorship.roadmap.Java_Core.step6_Collections.topic2_Set.task1_HashSet.subtask3_SetIntersection;

import java.util.HashSet;

public class SetIntersection {
    public static void main(String[] args) {
        HashSet<String> name1 = new HashSet<>();
        HashSet<String> name2 = new HashSet<>();
        for (String s : name1) {
            if(name2.contains(s)) System.out.println(s);
        }
    }
}

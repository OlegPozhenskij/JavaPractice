package mentorship.roadmap.Java_Core.step6_Collections.topic4_Map.subtask3_TopScoper;

import java.util.HashMap;

public class TopScorer {
    public static void main(String[] args) {
        HashMap<String, Integer> asd = new HashMap<>();
        asd.put("asd", 1);
        asd.put("qwe", 3);
        asd.put("zxc", 2);
        System.out.println(asd.values().stream().max(Integer::compareTo).get());
    }
}

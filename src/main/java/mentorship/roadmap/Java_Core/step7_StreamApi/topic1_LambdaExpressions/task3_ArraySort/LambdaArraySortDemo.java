package mentorship.roadmap.Java_Core.step7_StreamApi.topic1_LambdaExpressions.task3_ArraySort;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LambdaArraySortDemo {
    public static void main(String[] args) {
        String[] str = new String[]{"Java", "Lambfffda", "Stream", "API"};
        List<String> l = Arrays.stream(str).sorted(Comparator.comparingInt(String::length)).toList();
        System.out.println(l);
    }
}

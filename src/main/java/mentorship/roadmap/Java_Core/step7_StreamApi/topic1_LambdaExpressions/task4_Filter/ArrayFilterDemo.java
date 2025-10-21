package mentorship.roadmap.Java_Core.step7_StreamApi.topic1_LambdaExpressions.task4_Filter;

import java.util.ArrayList;
import java.util.List;

public class ArrayFilterDemo {
    public static <T> List<T> filterArray(T[] array, MyPredicate<T> predicate) {
        List<T> list = new ArrayList<>();
        for (T a : array) {
            if (predicate.test(a)) list.add(a);
        }
        return list;
    }

    public static void main(String[] args) {
        Integer[] i = new Integer[]{5, 12, 7, 20, 3};
        System.out.println(filterArray(i, (t) -> t > 10));
    }
}

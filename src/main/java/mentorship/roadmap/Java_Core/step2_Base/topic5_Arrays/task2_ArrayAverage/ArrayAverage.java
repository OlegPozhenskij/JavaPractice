package mentorship.roadmap.Java_Core.step2_Base.topic5_Arrays.task2_ArrayAverage;

import java.util.Arrays;

public class ArrayAverage {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5};
        System.out.println(Arrays.stream(arr).sum() / arr.length);
    }
}

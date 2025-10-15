package mentorship.roadmap.Java_Core.step2_Base.topic7_Methods.task4_MinMaxFinder;

import java.util.Arrays;

public class MinMaxFinder {
    private static int[] findMinMax(int[] numbers) {
        int[] arr = new int[2];
        arr[0] = Arrays.stream(numbers).min().getAsInt();
        arr[1] = Arrays.stream(numbers).max().getAsInt();
        return arr;
    }

    public static void main(String[] args) {
        try {
            findMinMax(new int[]{1, 2, 3, 0, 4, 5, 6});
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

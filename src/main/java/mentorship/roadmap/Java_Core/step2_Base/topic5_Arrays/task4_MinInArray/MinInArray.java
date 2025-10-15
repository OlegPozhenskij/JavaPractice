package mentorship.roadmap.Java_Core.step2_Base.topic5_Arrays.task4_MinInArray;

import java.util.Arrays;

public class MinInArray {
    public static void main(String[] args) {
        int[] arr = new int[]{3, 5, 1, 2, 7};
        try {
            System.out.println(Arrays.stream(arr).min().getAsInt());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        int lowest = Integer.MAX_VALUE;
        for (int i : arr) if (i < lowest) lowest = i;
        System.out.println(lowest);
    }
}

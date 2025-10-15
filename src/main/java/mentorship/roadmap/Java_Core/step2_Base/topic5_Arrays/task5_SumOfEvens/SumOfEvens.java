package mentorship.roadmap.Java_Core.step2_Base.topic5_Arrays.task5_SumOfEvens;

import java.util.Arrays;

public class SumOfEvens {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5, 6};
        System.out.println(Arrays.stream(arr).filter(x -> x % 2 == 0).sum());

        int sum = 0;
        for (int i : arr) {
            if (i % 2 == 0) sum += i;
        }
        System.out.println(sum);
    }
}

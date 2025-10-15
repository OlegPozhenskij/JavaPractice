package mentorship.roadmap.Java_Core.step2_Base.topic7_Methods.task2_EvenNumbersArray;

import java.util.Arrays;

public class EvenNumbersArray {
    private static int[] getEvenNumbers(int n) {
        int[] res = new int[n];
        int counter = 0;
        for(int i = 1; counter < n; i++) {
            if (i % 2 == 0) {
                res[counter] = i;
                counter++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(getEvenNumbers(5)));
    }
}

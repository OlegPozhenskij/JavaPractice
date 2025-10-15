package mentorship.roadmap.Java_Core.step2_Base.topic7_Methods.task1_AverageCalculator;

import java.util.Arrays;

public class AverageCalculator {
    private static double getAverage(double[] numbers) {
        return Arrays.stream(numbers).sum() / numbers.length;
    }

    public static void main(String[] args) {
        System.out.println(getAverage(new double[]{1.3, 2.56, 3.1, 4.95, 5.485}));
    }
}

package mentorship.roadmap.Java_Core.step2_Base.topic4_Loops.task6_FactorialFor;

import java.math.BigInteger;

public class FactorialFor {
    public static void main(String[] args) {
        int n = 15; BigInteger sum = BigInteger.valueOf(1);
        for (int i = 1; i <= n; i++) {
            sum = sum.multiply(BigInteger.valueOf(i));
        }
        System.out.println(sum);
    }
}

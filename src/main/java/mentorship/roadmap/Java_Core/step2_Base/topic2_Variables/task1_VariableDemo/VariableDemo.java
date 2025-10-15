package mentorship.roadmap.Java_Core.step2_Base.topic2_Variables.task1_VariableDemo;

import java.util.Random;

public class VariableDemo {
    static Random r = new Random();
    static int i = r.nextInt();
    static double d = r.nextDouble();
    static boolean b = r.nextBoolean();

    public static void main(String[] args) {
        System.out.printf("%d | %f | %b", i, d, b);
    }

}

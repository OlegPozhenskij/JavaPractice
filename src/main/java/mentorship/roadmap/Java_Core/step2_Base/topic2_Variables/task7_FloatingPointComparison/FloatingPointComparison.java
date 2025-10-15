package mentorship.roadmap.Java_Core.step2_Base.topic2_Variables.task7_FloatingPointComparison;

public class FloatingPointComparison {
    private static final double EPSILON = 0.000001;
    public static void main(String[] args) {
        double d1 = 12.50000000;
        double d2 = 12.50000001;
        System.out.println(d1 == d2);
        System.out.println(Math.abs(d1 - d2) < EPSILON);
    }
}

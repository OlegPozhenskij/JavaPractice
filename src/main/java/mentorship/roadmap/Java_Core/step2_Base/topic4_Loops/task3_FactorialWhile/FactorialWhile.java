package mentorship.roadmap.Java_Core.step2_Base.topic4_Loops.task3_FactorialWhile;

public class FactorialWhile {
    public static void main(String[] args) {
        int n = 5; int i = 1; int res = 1;
        while (i <= n) {
            res *= i;
            i++;
        }
        System.out.println(res);
    }
}

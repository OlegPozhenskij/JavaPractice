package mentorship.roadmap.Java_Core.step2_Base.topic4_Loops.task2_SumWhileLoop;

public class SumWhileLoop {
    public static void main(String[] args) {
        int N = 100; int i = 1; int res = 0;
        while (i <= N) {
            res += i;
            i++;
        }
        System.out.println(res);
    }
}

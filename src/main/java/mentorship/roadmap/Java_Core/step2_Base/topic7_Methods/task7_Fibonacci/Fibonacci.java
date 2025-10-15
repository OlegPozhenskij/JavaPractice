package mentorship.roadmap.Java_Core.step2_Base.topic7_Methods.task7_Fibonacci;

public class Fibonacci {
    private static long fibonacci(int n) { //данамическое программирование, либо можно через рекурсию
        if (n <= 1) return n;

        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println(fibonacci(6));
    }
}

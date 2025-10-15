package mentorship.roadmap.Java_Core.step2_Base.topic7_Methods.task6_PrimeChecker;

public class PrimeChecker {
    private static boolean isPrime(int number) {
        if (number <= 1) return false;

        for (int i = 2; i < number; i++) if (number % i == 0) return false;

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPrime(17));
    }
}

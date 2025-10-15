package mentorship.roadmap.Java_Core.step2_Base.topic3_Conditionals.task8_FizzBuzz;

import java.util.Scanner;

public class FizzBuzz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int a = scanner.nextInt();

            if (a % 3 == 0) {
                if (a % 5 == 0) System.out.println("FizzBuzz");
                else System.out.println("Fizz");
            } else if (a % 5 == 0) System.out.println("Buzz");
            else System.out.println(a);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

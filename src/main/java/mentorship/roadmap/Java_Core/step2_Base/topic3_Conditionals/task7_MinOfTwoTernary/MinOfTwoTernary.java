package mentorship.roadmap.Java_Core.step2_Base.topic3_Conditionals.task7_MinOfTwoTernary;

import java.util.Scanner;

public class MinOfTwoTernary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int a = scanner.nextInt();
            int b = scanner.nextInt();

            System.out.println(a < b ? a : b);
            System.out.println(Math.min(a, b));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

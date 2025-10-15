package mentorship.roadmap.Java_Core.step2_Base.topic3_Conditionals.task6_PositiveCheckTernary;

import java.util.Scanner;

public class PositiveCheckTernary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int num = scanner.nextInt();
            String result = (num > 0) ? "Положительное" : (num == 0) ? "Нулевое" : "Отрицательное";
            System.out.println(result);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

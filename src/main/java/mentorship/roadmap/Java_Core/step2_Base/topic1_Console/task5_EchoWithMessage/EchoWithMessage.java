package mentorship.roadmap.Java_Core.step2_Base.topic1_Console.task5_EchoWithMessage;

import java.util.Scanner;

public class EchoWithMessage {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Введите текст:");
        String inputStr = scanner.nextLine();
        System.out.printf("Вы ввели: %s. Спасибо!%n", inputStr);
    }
}

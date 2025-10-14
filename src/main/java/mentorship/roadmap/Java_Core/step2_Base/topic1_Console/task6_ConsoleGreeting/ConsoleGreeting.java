package mentorship.roadmap.Java_Core.step2_Base.topic1_Console.task6_ConsoleGreeting;

import java.util.Scanner;

public class ConsoleGreeting {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Введите текст:");
        String inputStr = scanner.nextLine();
        System.out.printf("Привет, %s! Добро пожаловать в Java.%n", inputStr);
    }
}

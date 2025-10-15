package mentorship.roadmap.Java_Core.step2_Base.topic4_Loops.task7_StringAnalyzer;

import java.util.Scanner;

public class StringAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            String s = scanner.nextLine();
            int digits = 0, letters = 0, whites = 0, others = 0;
            for (Character ch : s.toCharArray()) {
                if (Character.isDigit(ch)) digits++;
                else if (Character.isLetter(ch)) letters++;
                else if (Character.isWhitespace(ch)) whites++;
                else others++;
            }
            System.out.printf("""
                \n=== Статистика строки ===
                Цифры: %d
                Буквы: %d
                Пробелы: %d
                Другие символы: %d
                Всего символов: %d
                """, digits, letters, whites, others, s.length());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

package mentorship.roadmap.Java_Core.step6_Collections.topic2_Set.task1_HashSet.subtask2_DuplicateCheker;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class DuplicateChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<String> set = new HashSet<>();
        while (true) {
            String s = scanner.nextLine();
            if (s.equals("стоп")) break;
            if (set.contains(s)) {
                System.out.println("Дубликат");
                continue;
            }
            set.add(s);
        }
        System.out.println(set);
    }
}
